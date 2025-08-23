package com.expedia.bookings.data.utils;

import com.expedia.bookings.platformfeatures.pos.AssetSource;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileAssetProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H\u0016J\f\u0010\t\u001a\u00020\u0003*\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/utils/FileAssetProvider;", "Lcom/expedia/bookings/platformfeatures/pos/AssetSource;", "directoryName", "", "<init>", "(Ljava/lang/String;)V", "open", "Ljava/io/FileInputStream;", "fileName", "capitalize", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FileAssetProvider implements AssetSource {
    public static final int $stable = 0;

    @NotNull
    private final String directoryName;

    public FileAssetProvider(@NotNull String directoryName) {
        Intrinsics.checkNotNullParameter(directoryName, "directoryName");
        this.directoryName = directoryName;
    }

    private final String capitalize(String str) {
        String strValueOf;
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb4 = new StringBuilder();
        char cCharAt = str.charAt(0);
        if (Character.isLowerCase(cCharAt)) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            strValueOf = CharsKt.m130184c(cCharAt, US);
        } else {
            strValueOf = String.valueOf(cCharAt);
        }
        sb4.append((Object) strValueOf);
        String strSubstring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb4.append(strSubstring);
        return sb4.toString();
    }

    @Override // com.expedia.bookings.platformfeatures.pos.AssetSource
    @NotNull
    public FileInputStream open(@NotNull String fileName) throws FileNotFoundException {
        FileInputStream fileInputStream;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream("../project/build/intermediates/assets/" + this.directoryName + "Debug/" + fileName);
        } catch (Exception unused) {
            fileInputStream = null;
        }
        try {
            String str = this.directoryName;
            fileInputStream2 = new FileInputStream("../project/build/intermediates/assets/" + str + "Debug/merge" + capitalize(str) + "DebugAssets/" + fileName);
        } catch (Exception unused2) {
        }
        if (fileInputStream != null) {
            return fileInputStream;
        }
        if (fileInputStream2 != null) {
            return fileInputStream2;
        }
        throw new FileNotFoundException("Could not find file in 8.2.x or 8.3.x");
    }
}
