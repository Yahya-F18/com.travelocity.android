package iu2;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18410b1;
import db3.C21571b;
import db3.C21585p;
import db3.EGDSColorTheme;
import eb3.C24469a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p423m3.C46079q1;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pd3.EnumC59952a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import za3.C87006f;

/* compiled from: TripsUIImageCarouselSheet.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001aA\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\tH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0014\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a!\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "startImageIdentifier", "Liu2/i;", "carouselSheet", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "", "dismissSheet", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Liu2/i;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "o", "(Landroidx/compose/runtime/a;I)V", "", "Liu2/c;", "items", "Liu2/j;", "viewModel", "s", "(Ljava/util/List;Liu2/j;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "media", "m", "(Liu2/c;Landroidx/compose/runtime/a;I)V", "j", "(Liu2/c;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iu2.b0 */
/* loaded from: classes2.dex */
public final class C35592b0 {

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"iu2/b0$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: iu2.b0$a */
    public static final class a implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ Window f136066a;

        /* renamed from: b */
        public final /* synthetic */ View f136067b;

        /* renamed from: c */
        public final /* synthetic */ Ref.ObjectRef f136068c;

        public a(Window window, View view, Ref.ObjectRef objectRef) {
            this.f136066a = window;
            this.f136067b = view;
            this.f136068c = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            Window window = this.f136066a;
            if (window != null) {
                C46079q1.m145379a(window, this.f136067b).m145425e(true);
                Integer num = (Integer) this.f136068c.f160328d;
                if (num != null) {
                    this.f136066a.setStatusBarColor(num.intValue());
                }
            }
        }
    }

    /* compiled from: TripsUIImageCarouselSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iu2.b0$b */
    public static final class b implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<GalleryMedia> f136069d;

        public b(List<GalleryMedia> list) {
            this.f136069d = list;
        }

        /* renamed from: a */
        public final void m106300a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            if ((i15 & 6) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 4 : 2;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(923353255, i15, -1, "com.eg.shareduicomponents.trips.gallery.TripsUIImageCarousel.<anonymous> (TripsUIImageCarouselSheet.kt:123)");
            }
            C35592b0.m106285j(this.f136069d.get(i14), null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m106300a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsUIImageCarouselSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: iu2.b0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ImageCarouselViewModel f136070d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f136071e;

        /* compiled from: TripsUIImageCarouselSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: iu2.b0$c$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
            public a(Object obj) {
                super(0, obj, ImageCarouselViewModel.class, "dismiss", "dismiss()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((ImageCarouselViewModel) this.receiver).m106328a();
            }
        }

        /* compiled from: TripsUIImageCarouselSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: iu2.b0$c$b */
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
            public b(Object obj) {
                super(0, obj, ImageCarouselViewModel.class, "dismiss", "dismiss()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((ImageCarouselViewModel) this.receiver).m106328a();
            }
        }

        /* compiled from: TripsUIImageCarouselSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: iu2.b0$c$c, reason: collision with other inner class name */
        public static final class C89816c implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ImageCarouselViewModel f136072d;

            public C89816c(ImageCarouselViewModel imageCarouselViewModel) {
                this.f136072d = imageCarouselViewModel;
            }

            /* renamed from: a */
            public final void m106302a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(902210283, i14, -1, "com.eg.shareduicomponents.trips.gallery.TripsUIImageCarouselSheet.<anonymous>.<anonymous> (TripsUIImageCarouselSheet.kt:76)");
                }
                C35592b0.m106294s(this.f136072d.m106329b(), this.f136072d, null, interfaceC3048a, 0, 4);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m106302a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public c(ImageCarouselViewModel imageCarouselViewModel, Modifier modifier) {
            this.f136070d = imageCarouselViewModel;
            this.f136071e = modifier;
        }

        /* renamed from: a */
        public final void m106301a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1107744524, i14, -1, "com.eg.shareduicomponents.trips.gallery.TripsUIImageCarouselSheet.<anonymous> (TripsUIImageCarouselSheet.kt:64)");
            }
            C35592b0.m106290o(interfaceC3048a, 0);
            ImageCarouselViewModel imageCarouselViewModel = this.f136070d;
            interfaceC3048a.mo12271u(1674182683);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(imageCarouselViewModel);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(imageCarouselViewModel);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            KFunction kFunction = (KFunction) objMo12199O;
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(this.f136071e, "image-carousel-sheet-tag");
            String strM106331d = this.f136070d.m106331d();
            ImageCarouselViewModel imageCarouselViewModel2 = this.f136070d;
            interfaceC3048a.mo12271u(1674190427);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(imageCarouselViewModel2);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(imageCarouselViewModel2);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C87006f.m273043a(modifierM15206a, null, (Function0) kFunction, new AbstractC7990d.e(strM106331d, (Function0) ((KFunction) objMo12199O2), this.f136070d.m106330c(), null, null, null, false, C76975c.m241308e(902210283, true, new C89816c(this.f136070d), interfaceC3048a, 54), 56, null), false, interfaceC3048a, (AbstractC7990d.e.f41035o << 9) | 24576, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m106301a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsUIImageCarouselSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iu2.b0$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f136073a;

        static {
            int[] iArr = new int[EnumC35595d.values().length];
            try {
                iArr[EnumC35595d.f136089d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC35595d.f136090e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f136073a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m106285j(@org.jetbrains.annotations.NotNull final iu2.GalleryMedia r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iu2.C35592b0.m106285j(iu2.c, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m106286k(GalleryMedia galleryMedia, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, galleryMedia.getPosition().getAccessibility());
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m106287l(GalleryMedia galleryMedia, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106285j(galleryMedia, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m106288m(@NotNull final GalleryMedia media, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(media, "media");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(56894531);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(media) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(56894531, i15, -1, "com.eg.shareduicomponents.trips.gallery.ImageCarrouselMedia (TripsUIImageCarouselSheet.kt:129)");
            }
            int i16 = d.f136073a[media.getMediaType().ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(-405768474);
                C18399a0.m45666b(new AbstractC62206h.Remote(media.getUrl(), false, null, false, 14, null), null, media.getDescription(), new AbstractC62205g.FillMaxWidth(0.0f, 1, null), EnumC62199a.f247571h, null, null, 100, false, null, null, null, null, interfaceC3048aMo12172C, 12607488, 0, 8034);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i16 != 2) {
                    interfaceC3048aMo12172C.mo12271u(1788024802);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-405454444);
                String url = media.getUrl();
                EnumC59952a enumC59952a = EnumC59952a.f238315h;
                String thumbnail = media.getThumbnail();
                if (thumbnail == null) {
                    thumbnail = "";
                }
                C18410b1.m45756i(url, enumC59952a, C3080h.m12844b(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null)), thumbnail, EnumC62199a.f247571h, false, null, null, true, true, interfaceC3048aMo12172C, 918774192, 64);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iu2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35592b0.m106289n(media, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m106289n(GalleryMedia galleryMedia, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106288m(galleryMedia, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m106290o(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(324832278);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(324832278, i14, -1, "com.eg.shareduicomponents.trips.gallery.ThemeTheWindowDark (TripsUIImageCarouselSheet.kt:83)");
            }
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iu2.v
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C35592b0.m106291p(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            final EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d());
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1090715065);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(view) | interfaceC3048aMo12172C.mo12268t(eGDSColorTheme);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: iu2.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35592b0.m106292q(view, eGDSColorTheme, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: iu2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35592b0.m106293r(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m106291p(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106290o(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Integer] */
    /* renamed from: q */
    public static final InterfaceC53418c0 m106292q(View view, EGDSColorTheme eGDSColorTheme, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Context context = view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        Window window = activity != null ? activity.getWindow() : null;
        if (window != null) {
            objectRef.f160328d = Integer.valueOf(window.getStatusBarColor());
            window.setStatusBarColor(ColorKt.m279789toArgb8_81llA(eGDSColorTheme != null ? eGDSColorTheme.getSurface() : Color.INSTANCE.m13138h()));
            C46079q1.m145379a(window, view).m145425e(false);
        }
        return new a(window, view, objectRef);
    }

    /* renamed from: r */
    public static final Unit m106293r(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106290o(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m106294s(@org.jetbrains.annotations.NotNull final java.util.List<iu2.GalleryMedia> r20, @org.jetbrains.annotations.NotNull final iu2.ImageCarouselViewModel r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iu2.C35592b0.m106294s(java.util.List, iu2.j, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m106295t(ImageCarouselViewModel imageCarouselViewModel, int i14) {
        imageCarouselViewModel.m106333f();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m106296u(List list, ImageCarouselViewModel imageCarouselViewModel, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106294s(list, imageCarouselViewModel, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m106297v(Modifier modifier, @NotNull final String startImageIdentifier, @NotNull final ImageCarouselSheet carouselSheet, InterfaceC74590v interfaceC74590v, @NotNull final Function0<Unit> dismissSheet, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final InterfaceC74590v tracking;
        Intrinsics.checkNotNullParameter(startImageIdentifier, "startImageIdentifier");
        Intrinsics.checkNotNullParameter(carouselSheet, "carouselSheet");
        Intrinsics.checkNotNullParameter(dismissSheet, "dismissSheet");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1690843571);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(startImageIdentifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(carouselSheet) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            if ((i15 & 8) == 0) {
                tracking = interfaceC74590v;
                int i18 = interfaceC3048aMo12172C.mo12203Q(tracking) ? 2048 : 1024;
                i16 |= i18;
            } else {
                tracking = interfaceC74590v;
            }
            i16 |= i18;
        } else {
            tracking = interfaceC74590v;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(dismissSheet) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                if (i17 != 0) {
                    modifier = Modifier.INSTANCE;
                }
                if ((i15 & 8) != 0) {
                    i16 &= -7169;
                    tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                }
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 8) != 0) {
                    i16 &= -7169;
                }
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1690843571, i16, -1, "com.eg.shareduicomponents.trips.gallery.TripsUIImageCarouselSheet (TripsUIImageCarouselSheet.kt:52)");
            }
            interfaceC3048aMo12172C.mo12271u(981785736);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new ImageCarouselViewModel(tracking, dismissSheet, startImageIdentifier, carouselSheet);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C24469a.m72288b(C21571b.m63344a(interfaceC3048aMo12172C, 0), null, false, C76975c.m241308e(-1107744524, true, new c((ImageCarouselViewModel) objMo12199O, modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iu2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35592b0.m106298w(modifier2, startImageIdentifier, carouselSheet, tracking, dismissSheet, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m106298w(Modifier modifier, String str, ImageCarouselSheet imageCarouselSheet, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106297v(modifier, str, imageCarouselSheet, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
