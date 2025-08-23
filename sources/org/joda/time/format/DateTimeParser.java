package org.joda.time.format;

/* loaded from: classes11.dex */
public interface DateTimeParser {
    int estimateParsedLength();

    int parseInto(DateTimeParserBucket dateTimeParserBucket, String str, int i14);
}
