package au3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.HidesMembers;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Exceptions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\"$\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\b*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, m122960d2 = {"", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Throwable;)Ljava/lang/String;", "exception", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "", "b", "(Ljava/lang/Throwable;)Ljava/util/List;", "getSuppressedExceptions$annotations", "(Ljava/lang/Throwable;)V", "suppressedExceptions", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/ExceptionsKt")
/* renamed from: au3.b */
/* loaded from: classes11.dex */
public class C5427b {
    @SinceKotlin
    @HidesMembers
    /* renamed from: a */
    public static void m25156a(@NotNull Throwable th4, @NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(th4, "<this>");
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (th4 != exception) {
            PlatformImplementationsKt.f160184a.mo123684a(th4, exception);
        }
    }

    @NotNull
    /* renamed from: b */
    public static List<Throwable> m25157b(@NotNull Throwable th4) {
        Intrinsics.checkNotNullParameter(th4, "<this>");
        return PlatformImplementationsKt.f160184a.mo123686c(th4);
    }

    @SinceKotlin
    @NotNull
    /* renamed from: c */
    public static String m25158c(@NotNull Throwable th4) {
        Intrinsics.checkNotNullParameter(th4, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th4.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
