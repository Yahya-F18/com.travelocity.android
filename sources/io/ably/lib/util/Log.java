package io.ably.lib.util;

import java.io.PrintStream;

/* loaded from: classes11.dex */
public class Log {
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int NONE = 99;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    public static final LogHandler defaultHandler;
    public static final int defaultLevel = 5;
    public static LogHandler handler = null;
    public static int level = 5;
    private static String[] severities;

    public static class DefaultHandler implements LogHandler {
        @Override // io.ably.lib.util.Log.LogHandler
        public void println(int i14, String str, String str2, Throwable th4) {
            println(System.out, i14, str, str2, th4);
        }

        public void println(PrintStream printStream, int i14, String str, String str2, Throwable th4) {
            printStream.print("(" + Log.severities[i14] + "): ");
            if (str != null && str.length() != 0) {
                printStream.print(str + ": ");
            }
            if (str2 != null && str2.length() != 0) {
                printStream.print(str2);
            }
            printStream.println();
            if (th4 != null) {
                th4.printStackTrace(printStream);
            }
        }
    }

    public interface LogHandler {
        void println(int i14, String str, String str2, Throwable th4);
    }

    static {
        DefaultHandler defaultHandler2 = new DefaultHandler();
        defaultHandler = defaultHandler2;
        handler = defaultHandler2;
        severities = new String[]{"", "", "VERBOSE", "DEBUG", "INFO", "WARN", "ERROR", "ASSERT"};
    }

    /* renamed from: d */
    public static int m104744d(String str, String str2) {
        print(3, str, str2, null);
        return 0;
    }

    /* renamed from: e */
    public static int m104746e(String str, String str2) {
        print(6, str, str2, null);
        return 0;
    }

    /* renamed from: i */
    public static int m104748i(String str, String str2) {
        print(4, str, str2, null);
        return 0;
    }

    private static void print(int i14, String str, String str2, Throwable th4) {
        if (i14 >= level) {
            handler.println(i14, str, str2, th4);
        }
    }

    public static void setHandler(LogHandler logHandler) {
        if (logHandler == null) {
            logHandler = defaultHandler;
        }
        handler = logHandler;
    }

    public static void setLevel(int i14) {
        if (i14 == 0) {
            i14 = 5;
        }
        level = i14;
    }

    /* renamed from: v */
    public static int m104750v(String str, String str2) {
        print(2, str, str2, null);
        return 0;
    }

    /* renamed from: w */
    public static int m104752w(String str, String str2) {
        print(5, str, str2, null);
        return 0;
    }

    /* renamed from: d */
    public static int m104745d(String str, String str2, Throwable th4) {
        print(3, str, str2, th4);
        return 0;
    }

    /* renamed from: e */
    public static int m104747e(String str, String str2, Throwable th4) {
        print(6, str, str2, th4);
        return 0;
    }

    /* renamed from: i */
    public static int m104749i(String str, String str2, Throwable th4) {
        print(4, str, str2, th4);
        return 0;
    }

    /* renamed from: v */
    public static int m104751v(String str, String str2, Throwable th4) {
        print(2, str, str2, th4);
        return 0;
    }

    /* renamed from: w */
    public static int m104753w(String str, String str2, Throwable th4) {
        print(5, str, str2, th4);
        return 0;
    }

    /* renamed from: w */
    public static int m104754w(String str, Throwable th4) {
        print(5, str, null, th4);
        return 0;
    }
}
