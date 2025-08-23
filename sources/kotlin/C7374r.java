package kotlin;

import a12.AbstractC0109c;
import a12.C0111e;
import a12.EnumC0110d;
import android.content.res.Resources;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.C53512x1;
import kotlin.C7374r;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71326e;
import p658v0.C76975c;

/* compiled from: ShareView.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aP\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\t\"\u00020\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a?\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "La12/d;", "Lkotlin/ParameterName;", "name", "shareType", "", "onAppSelect", "", "shareTypes", "d", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;[La12/d;Landroidx/compose/runtime/a;II)V", "La12/c;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "contentDescription", "Lkotlin/Function0;", "onClick", "g", "(Landroidx/compose/ui/Modifier;La12/d;La12/c;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "eg-share-sheet_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c12.r */
/* loaded from: classes19.dex */
public final class C7374r {

    /* compiled from: ShareView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: c12.r$a */
    public static final class a implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC0110d f38218d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC0109c f38219e;

        /* renamed from: f */
        public final /* synthetic */ String f38220f;

        /* renamed from: g */
        public final /* synthetic */ Function1<EnumC0110d, Unit> f38221g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(EnumC0110d enumC0110d, AbstractC0109c abstractC0109c, String str, Function1<? super EnumC0110d, Unit> function1) {
            this.f38218d = enumC0110d;
            this.f38219e = abstractC0109c;
            this.f38220f = str;
            this.f38221g = function1;
        }

        /* renamed from: h */
        public static final Unit m31043h(Function1 function1, EnumC0110d enumC0110d) {
            function1.invoke(enumC0110d);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m31044g(InterfaceC2039q AppTextWrapper, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AppTextWrapper, "$this$AppTextWrapper");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1652666078, i14, -1, "com.eg.shareduicomponents.egsharesheet.ui.ShareAppsView.<anonymous>.<anonymous> (ShareView.kt:29)");
            }
            EnumC0110d enumC0110d = this.f38218d;
            AbstractC0109c abstractC0109c = this.f38219e;
            String str = this.f38220f;
            interfaceC3048a.mo12271u(1566015196);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f38221g) | interfaceC3048a.mo12268t(this.f38218d);
            final Function1<EnumC0110d, Unit> function1 = this.f38221g;
            final EnumC0110d enumC0110d2 = this.f38218d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: c12.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7374r.a.m31043h(function1, enumC0110d2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C7374r.m31039g(null, enumC0110d, abstractC0109c, str, (Function0) objMo12199O, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m31044g(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m31036d(Modifier modifier, @NotNull final Function1<? super EnumC0110d, Unit> onAppSelect, @NotNull final EnumC0110d[] shareTypes, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(onAppSelect, "onAppSelect");
        Intrinsics.checkNotNullParameter(shareTypes, "shareTypes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-776985119);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = i14 | (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2);
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAppSelect) ? 32 : 16;
        }
        interfaceC3048aMo12172C.mo12209T(-1351781151, Integer.valueOf(shareTypes.length));
        for (EnumC0110d enumC0110d : shareTypes) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC0110d) ? 256 : 0;
        }
        interfaceC3048aMo12172C.mo12219Y();
        if ((i16 & 896) == 0) {
            i16 |= 128;
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            modifier2 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-776985119, i18, -1, "com.eg.shareduicomponents.egsharesheet.ui.ShareAppsView (ShareView.kt:22)");
            }
            ArrayList arrayList = new ArrayList(shareTypes.length);
            for (EnumC0110d enumC0110d2 : shareTypes) {
                if (!C0111e.m333h(enumC0110d2, interfaceC3048aMo12172C, 0)) {
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F != null) {
                        interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c12.n
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C7374r.m31037e(modifier2, onAppSelect, shareTypes, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                String strM326a = C0111e.m326a(enumC0110d2, interfaceC3048aMo12172C, 0);
                C7358b.m30998b(modifier2, strM326a, C76975c.m241308e(-1652666078, true, new a(enumC0110d2, C0111e.m330e(enumC0110d2, interfaceC3048aMo12172C, 0), strM326a, onAppSelect), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i18 & 14) | 384, 0);
                arrayList.add(Unit.f159932a);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: c12.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7374r.m31038f(modifier2, onAppSelect, shareTypes, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m31037e(Modifier modifier, Function1 function1, EnumC0110d[] enumC0110dArr, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m31036d(modifier, function1, (EnumC0110d[]) Arrays.copyOf(enumC0110dArr, enumC0110dArr.length), interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m31038f(Modifier modifier, Function1 function1, EnumC0110d[] enumC0110dArr, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m31036d(modifier, function1, (EnumC0110d[]) Arrays.copyOf(enumC0110dArr, enumC0110dArr.length), interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m31039g(Modifier modifier, final EnumC0110d enumC0110d, final AbstractC0109c abstractC0109c, final String str, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        String str2;
        Function0<Unit> function02;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1993291085);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC0110d) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(abstractC0109c) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
            str2 = str;
        } else {
            str2 = str;
            if ((i14 & 3072) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
            }
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i14 & 24576) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1993291085, i16, -1, "com.eg.shareduicomponents.egsharesheet.ui.ShareItemView (ShareView.kt:47)");
            }
            if (abstractC0109c instanceof AbstractC0109c.Bitmap) {
                interfaceC3048aMo12172C.mo12271u(-396242517);
                AbstractC0109c.Bitmap bitmap = (AbstractC0109c.Bitmap) abstractC0109c;
                if (bitmap.getImageBitmap() != null) {
                    C7367k.m31010g(modifier3, bitmap.getImageBitmap(), str2, Boolean.valueOf(enumC0110d != EnumC0110d.f524e), function02, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 3) & 896) | (57344 & i16), 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(abstractC0109c instanceof AbstractC0109c.IntResource)) {
                    interfaceC3048aMo12172C.mo12271u(-289877868);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-395842245);
                C7367k.m31011h(modifier3, C71326e.m223049c(((AbstractC0109c.IntResource) abstractC0109c).getIntResource(), interfaceC3048aMo12172C, 0), str, Boolean.TRUE, function0, interfaceC3048aMo12172C, (i16 & 14) | 3072 | ((i16 >> 3) & 896) | (57344 & i16), 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c12.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7374r.m31040h(modifier2, enumC0110d, abstractC0109c, str, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m31040h(Modifier modifier, EnumC0110d enumC0110d, AbstractC0109c abstractC0109c, String str, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31039g(modifier, enumC0110d, abstractC0109c, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
