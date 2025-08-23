package com.expedia.bookings.utils;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import kotlin.text.Charsets;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemPropertyReader.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/utils/DefaultSystemPropertyReader;", "Lcom/expedia/bookings/utils/SystemPropertyReader;", "<init>", "()V", "readProperty", "", Element.JSON_PROPERTY_KEY, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DefaultSystemPropertyReader implements SystemPropertyReader {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.utils.SystemPropertyReader
    public String readProperty(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            InputStream inputStream = Runtime.getRuntime().exec("getprop " + key).getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), Segment.SIZE);
            try {
                String line = bufferedReader.readLine();
                CloseableKt.m123703a(bufferedReader, null);
                return line;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
