package com.activeandroid.util;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class SqlParser {
    public static final int STATE_COMMENT = 2;
    public static final int STATE_COMMENT_BLOCK = 3;
    public static final int STATE_NONE = 0;
    public static final int STATE_STRING = 1;

    private static boolean isNewLine(char c14) {
        return c14 == '\r' || c14 == '\n';
    }

    private static boolean isWhitespace(char c14) {
        return c14 == '\r' || c14 == '\n' || c14 == '\t' || c14 == ' ';
    }

    public static List<String> parse(InputStream inputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        try {
            Tokenizer tokenizer = new Tokenizer(bufferedInputStream);
            loop0: while (true) {
                char c14 = 0;
                while (tokenizer.hasNext()) {
                    char next = (char) tokenizer.next();
                    if (c14 == 3) {
                        if (tokenizer.skip("*/")) {
                            break;
                        }
                    } else if (c14 == 2) {
                        if (isNewLine(next)) {
                            break;
                        }
                    } else if (c14 == 0 && tokenizer.skip("/*")) {
                        c14 = 3;
                    } else if (c14 == 0 && tokenizer.skip("--")) {
                        c14 = 2;
                    } else if (c14 == 0 && next == ';') {
                        arrayList.add(stringBuffer.toString().trim());
                        stringBuffer.setLength(0);
                    } else {
                        if (c14 == 0 && next == '\'') {
                            c14 = 1;
                        } else if (c14 == 1 && next == '\'') {
                            c14 = 0;
                        }
                        if (c14 == 0 || c14 == 1) {
                            if (c14 != 0 || !isWhitespace(next)) {
                                stringBuffer.append(next);
                            } else if (stringBuffer.length() > 0 && stringBuffer.charAt(stringBuffer.length() - 1) != ' ') {
                                stringBuffer.append(' ');
                            }
                        }
                    }
                }
            }
            IOUtils.closeQuietly(bufferedInputStream);
            if (stringBuffer.length() > 0) {
                arrayList.add(stringBuffer.toString().trim());
            }
            return arrayList;
        } catch (Throwable th4) {
            IOUtils.closeQuietly(bufferedInputStream);
            throw th4;
        }
    }
}
