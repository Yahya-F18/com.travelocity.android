package androidx.compose.foundation;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.graphics.painter.BitmapPainter;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26244f;
import p275h1.AbstractC31158c;
import p275h1.C31156a;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: Image.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ab\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aU\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/graphics/b1;", "bitmap", "", "contentDescription", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/c;", "alignment", "Landroidx/compose/ui/layout/l;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/u0;", "filterQuality", "", "b", "(Landroidx/compose/ui/graphics/b1;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;ILandroidx/compose/runtime/a;II)V", "Lh1/c;", PlaceTypes.PAINTER, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lh1/c;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;Landroidx/compose/runtime/a;II)V", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class ImageKt {

    /* compiled from: Image.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.ImageKt$a */
    public static final class C1855a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC31158c f9021d;

        /* renamed from: e */
        public final /* synthetic */ String f9022e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f9023f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC3070c f9024g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3323l f9025h;

        /* renamed from: i */
        public final /* synthetic */ float f9026i;

        /* renamed from: j */
        public final /* synthetic */ C3186j0 f9027j;

        /* renamed from: k */
        public final /* synthetic */ int f9028k;

        /* renamed from: l */
        public final /* synthetic */ int f9029l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1855a(AbstractC31158c abstractC31158c, String str, Modifier modifier, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, int i15) {
            super(2);
            this.f9021d = abstractC31158c;
            this.f9022e = str;
            this.f9023f = modifier;
            this.f9024g = interfaceC3070c;
            this.f9025h = interfaceC3323l;
            this.f9026i = f14;
            this.f9027j = c3186j0;
            this.f9028k = i14;
            this.f9029l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            ImageKt.m6659a(this.f9021d, this.f9022e, this.f9023f, this.f9024g, this.f9025h, this.f9026i, this.f9027j, interfaceC3048a, C53512x1.m167679a(this.f9028k | 1), this.f9029l);
        }
    }

    /* compiled from: Image.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.ImageKt$b */
    public static final class C1856b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f9030d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1856b(String str) {
            super(1);
            this.f9030d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241632d0(interfaceC77038w, this.f9030d);
            C77035t.m241654o0(interfaceC77038w, C77024i.INSTANCE.m241448d());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6659a(@org.jetbrains.annotations.NotNull p275h1.AbstractC31158c r18, java.lang.String r19, androidx.compose.p019ui.Modifier r20, androidx.compose.p019ui.InterfaceC3070c r21, androidx.compose.p019ui.layout.InterfaceC3323l r22, float r23, androidx.compose.p019ui.graphics.C3186j0 r24, androidx.compose.runtime.InterfaceC3048a r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.ImageKt.m6659a(h1.c, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.ui.c, androidx.compose.ui.layout.l, float, androidx.compose.ui.graphics.j0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m6660b(@NotNull InterfaceC3155b1 interfaceC3155b1, String str, Modifier modifier, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        Modifier modifier2 = (i16 & 4) != 0 ? Modifier.INSTANCE : modifier;
        InterfaceC3070c interfaceC3070cM12802e = (i16 & 8) != 0 ? InterfaceC3070c.INSTANCE.m12802e() : interfaceC3070c;
        InterfaceC3323l interfaceC3323lM14107e = (i16 & 16) != 0 ? InterfaceC3323l.INSTANCE.m14107e() : interfaceC3323l;
        float f15 = (i16 & 32) != 0 ? 1.0f : f14;
        C3186j0 c3186j02 = (i16 & 64) != 0 ? null : c3186j0;
        int iM77897b = (i16 & 128) != 0 ? InterfaceC26244f.INSTANCE.m77897b() : i14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1396260732, i15, -1, "androidx.compose.foundation.Image (Image.kt:152)");
        }
        boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC3155b1);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C31156a.m92905b(interfaceC3155b1, 0L, 0L, iM77897b, 6, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        m6659a((BitmapPainter) objMo12199O, str, modifier2, interfaceC3070cM12802e, interfaceC3323lM14107e, f15, c3186j02, interfaceC3048a, i15 & 4194288, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
