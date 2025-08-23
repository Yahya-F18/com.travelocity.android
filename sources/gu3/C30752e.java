package gu3;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: Utils.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t\"\u0015\u0010\f\u001a\u00020\u0007*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0015\u0010\u000e\u001a\u00020\u0007*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u000f"}, m122960d2 = {"Ljava/io/File;", "", "o", "(Ljava/io/File;)Z", "relative", "r", "(Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "", "s", "(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "p", "(Ljava/io/File;)Ljava/lang/String;", "extension", "q", "nameWithoutExtension", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/io/FilesKt")
@SourceDebugExtension
/* renamed from: gu3.e */
/* loaded from: classes11.dex */
public class C30752e extends C30751d {
    /* renamed from: o */
    public static boolean m91803o(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        while (true) {
            boolean z14 = true;
            for (File file2 : C30751d.m91802n(file)) {
                if (!file2.delete() && file2.exists()) {
                    z14 = false;
                } else {
                    if (z14) {
                        break;
                    }
                    z14 = false;
                }
            }
            return z14;
        }
    }

    @NotNull
    /* renamed from: p */
    public static String m91804p(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.m130324f1(name, '.', "");
    }

    @NotNull
    /* renamed from: q */
    public static String m91805q(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.m130346q1(name, TypeaheadConstants.DOT_VALUE, null, 2, null);
    }

    @NotNull
    /* renamed from: r */
    public static final File m91806r(@NotNull File file, @NotNull File relative) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(relative, "relative");
        if (C30749b.m91790b(relative)) {
            return relative;
        }
        String string = file.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() != 0) {
            char c14 = File.separatorChar;
            if (!StringsKt.m130311Z(string, c14, false, 2, null)) {
                return new File(string + c14 + relative);
            }
        }
        return new File(string + relative);
    }

    @NotNull
    /* renamed from: s */
    public static File m91807s(@NotNull File file, @NotNull String relative) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(relative, "relative");
        return m91806r(file, new File(relative));
    }
}
