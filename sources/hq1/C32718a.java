package hq1;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.AsyncImagePainter;
import coil.compose.C8501a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import db3.C21585p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import md0.EnumC46996bm;
import org.jetbrains.annotations.NotNull;
import p265g9.C29136b;
import p265g9.InterfaceC29139e;
import p283h9.C31572w;
import p469o9.C57178i;
import qc3.EnumC62199a;

/* compiled from: EgdsImage.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u0001*\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a0\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u000f\u001a\u00020\b*\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\u00118CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lmd0/bm;", "Lqc3/a;", "ratioWhenUnsupported", "d", "(Lmd0/bm;Lqc3/a;)Lqc3/a;", "", "url", "Lkotlin/Function1;", "Lo9/i$a;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Lcoil/compose/AsyncImagePainter;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lcoil/compose/AsyncImagePainter;", "b", "(Lo9/i$a;Ljava/lang/String;)Lo9/i$a;", "Lg9/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Lg9/e;", "svgImageLoader", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hq1.a */
/* loaded from: classes18.dex */
public final class C32718a {

    /* compiled from: EgdsImage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq1.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f123053a;

        static {
            int[] iArr = new int[EnumC46996bm.values().length];
            try {
                iArr[EnumC46996bm.f188596h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC46996bm.f188597i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC46996bm.f188598j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC46996bm.f188599k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC46996bm.f188600l.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC46996bm.f188601m.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f123053a = iArr;
        }
    }

    @JvmName
    /* renamed from: a */
    public static final InterfaceC29139e m96927a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-145227312);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-145227312, i14, -1, "com.eg.shareduicomponents.common.composable.egds.<get-svgImageLoader> (EgdsImage.kt:50)");
        }
        InterfaceC29139e.a aVar = new InterfaceC29139e.a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
        C29136b.a aVar2 = new C29136b.a();
        aVar2.m86725a(new C31572w.b(false, 1, null));
        InterfaceC29139e interfaceC29139eM86760b = aVar.m86762d(aVar2.m86730f()).m86760b();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC29139eM86760b;
    }

    /* renamed from: b */
    public static final C57178i.a m96928b(C57178i.a aVar, String str) {
        if (C41405k.m130421z(str, ".svg", false, 2, null)) {
            aVar.m178256e(new C31572w.b(false, 1, null));
        }
        return aVar;
    }

    @NotNull
    /* renamed from: c */
    public static final AsyncImagePainter m96929c(@NotNull String url, @NotNull Function1<? super C57178i.a, Unit> builder, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(builder, "builder");
        interfaceC3048a.mo12271u(939284814);
        if (C3049b.m12463J()) {
            C3049b.m12472S(939284814, i14, -1, "com.eg.shareduicomponents.common.composable.egds.svgRememberAsyncImagePainter (EgdsImage.kt:38)");
        }
        C57178i.a aVarM96928b = m96928b(new C57178i.a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).m178255d(url), url);
        builder.invoke(aVarM96928b);
        C57178i c57178iM178252a = aVarM96928b.m178252a();
        InterfaceC29139e interfaceC29139eM96927a = (InterfaceC29139e) interfaceC3048a.mo12231e(C21585p.m63429j());
        interfaceC3048a.mo12271u(306976236);
        if (interfaceC29139eM96927a == null) {
            interfaceC29139eM96927a = m96927a(interfaceC3048a, 0);
        }
        interfaceC3048a.mo12262r();
        AsyncImagePainter asyncImagePainterM34558d = C8501a.m34558d(c57178iM178252a, interfaceC29139eM96927a, null, null, null, 0, interfaceC3048a, 0, 60);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return asyncImagePainterM34558d;
    }

    @NotNull
    /* renamed from: d */
    public static final EnumC62199a m96930d(EnumC46996bm enumC46996bm, @NotNull EnumC62199a ratioWhenUnsupported) {
        Intrinsics.checkNotNullParameter(ratioWhenUnsupported, "ratioWhenUnsupported");
        switch (enumC46996bm == null ? -1 : a.f123053a[enumC46996bm.ordinal()]) {
            case 1:
                return EnumC62199a.f247571h;
            case 2:
                return EnumC62199a.f247572i;
            case 3:
                return EnumC62199a.f247569f;
            case 4:
                return EnumC62199a.f247573j;
            case 5:
                return EnumC62199a.f247570g;
            case 6:
                return EnumC62199a.f247568e;
            default:
                return ratioWhenUnsupported;
        }
    }

    /* renamed from: e */
    public static /* synthetic */ EnumC62199a m96931e(EnumC46996bm enumC46996bm, EnumC62199a enumC62199a, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC62199a = EnumC62199a.f247575l;
        }
        return m96930d(enumC46996bm, enumC62199a);
    }
}
