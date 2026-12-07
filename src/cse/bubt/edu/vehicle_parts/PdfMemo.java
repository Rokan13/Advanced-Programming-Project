package cse.bubt.edu.vehicle_parts;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Tiny PDF writer (no external library). Turns the plain-text memo into
 * an A4 PDF using the built-in Courier font, so columns stay aligned.
 */
public class PdfMemo {

    private static final int LINES_PER_PAGE = 55;
    private static final int FONT_SIZE = 11;
    private static final int LEADING = 14;
    private static final int LEFT = 50;
    private static final int TOP = 790;

    public static byte[] fromText(String text) {
        String[] lines = text.replace("\r", "").split("\n", -1);
        int pageCount = Math.max(1, (lines.length + LINES_PER_PAGE - 1) / LINES_PER_PAGE);

        // object numbers: 1 catalog, 2 pages, 3 font, then (page, content) pairs
        List<String> objs = new ArrayList<>();
        objs.add("<< /Type /Catalog /Pages 2 0 R >>");

        StringBuilder kids = new StringBuilder();
        for (int i = 0; i < pageCount; i++) kids.append(4 + 2 * i).append(" 0 R ");
        objs.add("<< /Type /Pages /Kids [ " + kids + "] /Count " + pageCount + " >>");
        objs.add("<< /Type /Font /Subtype /Type1 /BaseFont /Courier >>");

        for (int p = 0; p < pageCount; p++) {
            int pageObj = 4 + 2 * p;
            int contentObj = pageObj + 1;
            objs.add("<< /Type /Page /Parent 2 0 R /MediaBox [0 0 595 842] "
                    + "/Resources << /Font << /F1 3 0 R >> >> /Contents " + contentObj + " 0 R >>");

            StringBuilder s = new StringBuilder();
            s.append("BT\n/F1 ").append(FONT_SIZE).append(" Tf\n")
                    .append(LEADING).append(" TL\n")
                    .append(LEFT).append(' ').append(TOP).append(" Td\n");
            int from = p * LINES_PER_PAGE;
            int to = Math.min(lines.length, from + LINES_PER_PAGE);
            for (int i = from; i < to; i++) {
                s.append('(').append(escape(lines[i])).append(") Tj T*\n");
            }
            s.append("ET");
            String stream = s.toString();
            objs.add("<< /Length " + stream.length() + " >>\nstream\n" + stream + "\nendstream");
        }

        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            List<Integer> offsets = new ArrayList<>();
            out.write("%PDF-1.4\n".getBytes(StandardCharsets.ISO_8859_1));
            for (int i = 0; i < objs.size(); i++) {
                offsets.add(out.size());
                String o = (i + 1) + " 0 obj\n" + objs.get(i) + "\nendobj\n";
                out.write(o.getBytes(StandardCharsets.ISO_8859_1));
            }
            int xref = out.size();
            StringBuilder x = new StringBuilder();
            x.append("xref\n0 ").append(objs.size() + 1).append("\n");
            x.append("0000000000 65535 f \n");
            for (int off : offsets) x.append(String.format("%010d 00000 n \n", off));
            x.append("trailer\n<< /Size ").append(objs.size() + 1).append(" /Root 1 0 R >>\n");
            x.append("startxref\n").append(xref).append("\n%%EOF\n");
            out.write(x.toString().getBytes(StandardCharsets.ISO_8859_1));
            return out.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // escape PDF special characters, replace non-ASCII with '?'
    private static String escape(String s) {
        StringBuilder sb = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == ')' || ch == '\\') sb.append('\\').append(ch);
            else if (ch >= 32 && ch < 127) sb.append(ch);
            else if (ch == '\t') sb.append("    ");
            else sb.append('?');
        }
        return sb.toString();
    }
}