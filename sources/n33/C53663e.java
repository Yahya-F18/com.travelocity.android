package n33;

import com.caverock.androidsvg.SVGParseException;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ze0.C87149g;

/* compiled from: SvgFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Ln33/e;", "Ln33/k;", "<init>", "()V", "Ljava/io/InputStream;", "source", "Lze0/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/InputStream;)Lze0/g;", "b", "Ln33/k;", "delegate", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n33.e */
/* loaded from: classes3.dex */
public final class C53663e implements InterfaceC53669k {

    /* renamed from: a */
    @NotNull
    public static final C53663e f214989a = new C53663e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static InterfaceC53669k delegate = C53670l.f214994a;

    /* renamed from: c */
    public static final int f214991c = 8;

    @Override // n33.InterfaceC53669k
    @NotNull
    /* renamed from: a */
    public C87149g mo168278a(@NotNull InputStream source) throws SVGParseException {
        Intrinsics.checkNotNullParameter(source, "source");
        return delegate.mo168278a(source);
    }
}
