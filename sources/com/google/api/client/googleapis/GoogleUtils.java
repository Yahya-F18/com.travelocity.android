package com.google.api.client.googleapis;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public final class GoogleUtils {

    /* renamed from: a */
    public static final String f63345a;

    /* renamed from: b */
    public static final Integer f63346b;

    /* renamed from: c */
    public static final Integer f63347c;

    /* renamed from: d */
    public static final Integer f63348d;

    /* renamed from: e */
    public static final Pattern f63349e;

    static {
        String strM52221a = m52221a();
        f63345a = strM52221a;
        Pattern patternCompile = Pattern.compile("(\\d+)\\.(\\d+)\\.(\\d+)(-SNAPSHOT)?");
        f63349e = patternCompile;
        Matcher matcher = patternCompile.matcher(strM52221a);
        matcher.find();
        f63346b = Integer.valueOf(Integer.parseInt(matcher.group(1)));
        f63347c = Integer.valueOf(Integer.parseInt(matcher.group(2)));
        f63348d = Integer.valueOf(Integer.parseInt(matcher.group(3)));
    }

    private GoogleUtils() {
    }

    /* renamed from: a */
    public static String m52221a() throws IOException {
        String property = null;
        try {
            InputStream resourceAsStream = GoogleUtils.class.getResourceAsStream("google-api-client.properties");
            if (resourceAsStream != null) {
                try {
                    Properties properties = new Properties();
                    properties.load(resourceAsStream);
                    property = properties.getProperty("google-api-client.version");
                } finally {
                }
            }
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
        } catch (IOException unused) {
        }
        return property == null ? "unknown-version" : property;
    }
}
