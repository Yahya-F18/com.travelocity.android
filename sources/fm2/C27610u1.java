package fm2;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2773l2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.media3.datasource.C4224b;
import androidx.media3.datasource.C4225c;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.InterfaceC4371k;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import db3.C21585p;
import dm2.C22460f0;
import dm2.C22462g0;
import dm2.C22464h0;
import fm2.AbstractC27554c;
import ge.EgdsPlainText;
import gf3.C29858v0;
import gm2.EnumC30365s;
import io.ably.lib.transport.Defaults;
import java.util.List;
import jf3.AbstractC36591b;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.EnumC43634c;
import lf3.EGDSTeamSingleMediaItemConfig;
import lf3.EGDSTeamVideoCustomPlayerAttributes;
import lf3.EGDSTeamVideoParams;
import md0.EnumC46996bm;
import md0.ez2;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p200e5.C24023t;
import p200e5.InterfaceC24027x;
import p214em.ProductVideoCreator;
import p214em.ProductVideoInfo;
import p214em.Resolution;
import p453ns.ProductImage;
import pd3.EnumC59952a;
import qc3.AbstractC62206h;
import rz2.C66903q;
import tm2.C73742t0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;

/* compiled from: ProductCarouselVideoItem.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a5\u0010\b\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\n\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\n\u0010\t\u001aM\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aE\u0010\u0014\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0010\u001a\u00020\u00132\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010 \u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b \u0010!\u001a\u0011\u0010#\u001a\u00020\u000f*\u00020\"¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010&\u001a\u00020\u0013*\u0004\u0018\u00010\"2\b\b\u0002\u0010%\u001a\u00020\u0013¢\u0006\u0004\b&\u0010'¨\u0006*²\u0006\u000e\u0010)\u001a\u00020(8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lem/s;", "videoInfo", "Landroidx/media3/exoplayer/k;", "player", "Lkotlin/Function1;", "Lfm2/c;", "", "actionHandler", "A", "(Lem/s;Landroidx/media3/exoplayer/k;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "D", "Landroidx/compose/ui/Modifier;", "modifier", "", "videourl", "", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "o", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;FLem/s;Landroidx/media3/exoplayer/k;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lpd3/a;", "F", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lem/s;Lpd3/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "y", "(Landroidx/compose/ui/Modifier;Lem/s;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "Landroidx/media3/datasource/a$a;", "L", "(Landroid/content/Context;)Landroidx/media3/datasource/a$a;", "Lem/s$c;", "creator", "videoDescription", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Lem/s$c;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lmd0/bm;", "O", "(Lmd0/bm;)F", "ratioWhenUnsupported", "M", "(Lmd0/bm;Lpd3/a;)Lpd3/a;", "", "showPlaceholder", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fm2.u1 */
/* loaded from: classes2.dex */
public final class C27610u1 {

    /* compiled from: ProductCarouselVideoItem.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"fm2/u1$a", "Le5/x$d;", "", "state", "", "onPlaybackStateChanged", "(I)V", "onRenderedFirstFrame", "()V", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fm2.u1$a */
    public static final class a implements InterfaceC24027x.d {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f101721d;

        public a(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f101721d = interfaceC53449i1;
        }

        @Override // p200e5.InterfaceC24027x.d
        public void onPlaybackStateChanged(int state) {
            if (state == 3) {
                C27610u1.m82108p(this.f101721d, false);
            }
        }

        @Override // p200e5.InterfaceC24027x.d
        public void onRenderedFirstFrame() {
            C27610u1.m82108p(this.f101721d, false);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"fm2/u1$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fm2.u1$b */
    public static final class b implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC4371k f101722a;

        /* renamed from: b */
        public final /* synthetic */ a f101723b;

        public b(InterfaceC4371k interfaceC4371k, a aVar) {
            this.f101722a = interfaceC4371k;
            this.f101723b = aVar;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f101722a.mo20995o(this.f101723b);
        }
    }

    /* compiled from: ProductCarouselVideoItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fm2.u1$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101724a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f101725b;

        static {
            int[] iArr = new int[ez2.values().length];
            try {
                iArr[ez2.f190736g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ez2.f190737h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f101724a = iArr;
            int[] iArr2 = new int[EnumC46996bm.values().length];
            try {
                iArr2[EnumC46996bm.f188598j.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC46996bm.f188596h.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC46996bm.f188599k.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC46996bm.f188597i.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC46996bm.f188600l.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC46996bm.f188601m.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            f101725b = iArr2;
        }
    }

    /* renamed from: A */
    public static final void m82078A(final ProductVideoInfo productVideoInfo, @NotNull final InterfaceC4371k player, @NotNull final Function1<? super AbstractC27554c, Unit> actionHandler, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2129987109);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productVideoInfo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(player) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2129987109, i15, -1, "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselVideoItem (ProductCarouselVideoItem.kt:66)");
            }
            if (productVideoInfo == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fm2.m1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C27610u1.m82079B(productVideoInfo, player, actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            Modifier modifierMo7508d = C2024l.f10204a.mo7508d(companion, companion2.m12802e());
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m82081D(productVideoInfo, player, actionHandler, interfaceC3048aMo12172C, i15 & 1022);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: fm2.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27610u1.m82080C(productVideoInfo, player, actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m82079B(ProductVideoInfo productVideoInfo, InterfaceC4371k interfaceC4371k, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m82078A(productVideoInfo, interfaceC4371k, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m82080C(ProductVideoInfo productVideoInfo, InterfaceC4371k interfaceC4371k, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m82078A(productVideoInfo, interfaceC4371k, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m82081D(ProductVideoInfo productVideoInfo, @NotNull InterfaceC4371k player, @NotNull Function1<? super AbstractC27554c, Unit> actionHandler, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        EnumC46996bm aspectRatio;
        InterfaceC3048a interfaceC3048a2;
        final InterfaceC4371k interfaceC4371k;
        final Function1<? super AbstractC27554c, Unit> function1;
        List<ProductVideoInfo.Resolution> listM74692f;
        ProductVideoInfo.Resolution resolution;
        Resolution resolution2;
        List<ProductVideoInfo.Resolution> listM74692f2;
        ProductVideoInfo.Resolution resolution3;
        Resolution resolution4;
        final ProductVideoInfo productVideoInfo2 = productVideoInfo;
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(910002474);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productVideoInfo2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(player) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            function1 = actionHandler;
            interfaceC4371k = player;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(910002474, i15, -1, "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselVideoItemView (ProductCarouselVideoItem.kt:92)");
            }
            String url = (productVideoInfo2 == null || (listM74692f2 = productVideoInfo2.m74692f()) == null || (resolution3 = (ProductVideoInfo.Resolution) CollectionsKt.firstOrNull(listM74692f2)) == null || (resolution4 = resolution3.getResolution()) == null) ? null : resolution4.getUrl();
            if (productVideoInfo2 == null || (listM74692f = productVideoInfo2.m74692f()) == null || (resolution = (ProductVideoInfo.Resolution) CollectionsKt.firstOrNull(listM74692f)) == null || (resolution2 = resolution.getResolution()) == null || (aspectRatio = resolution2.getAspectRatio()) == null) {
                aspectRatio = EnumC46996bm.f188597i;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            ez2 videoType = productVideoInfo2 != null ? productVideoInfo2.getVideoType() : null;
            int i16 = videoType == null ? -1 : c.f101724a[videoType.ordinal()];
            if (i16 == 1) {
                int i17 = i15;
                String str = url;
                interfaceC3048aMo12172C.mo12271u(-2128872574);
                if (str == null) {
                    productVideoInfo2 = productVideoInfo;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC4371k = player;
                    function1 = actionHandler;
                } else {
                    int i18 = i17 << 9;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC4371k = player;
                    function1 = actionHandler;
                    m82107o(C3519q2.m15206a(companion, "SelfHostedVideoItem"), str, m82092O(aspectRatio), productVideoInfo, interfaceC4371k, function1, interfaceC3048a2, (i18 & 458752) | (i18 & 7168) | 6 | (57344 & i18));
                    productVideoInfo2 = productVideoInfo;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            } else if (i16 != 2) {
                interfaceC3048aMo12172C.mo12271u(-2127975062);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                function1 = actionHandler;
                interfaceC4371k = player;
            } else {
                interfaceC3048aMo12172C.mo12271u(-2128406303);
                if (url != null) {
                    m82083F(C2012h.m7455b(C2043r1.m7573h(companion, 0.0f, 1, null), m82092O(aspectRatio), false, 2, null), url, productVideoInfo2, m82091N(aspectRatio, null, 1, null), actionHandler, interfaceC3048aMo12172C, (i15 << 6) & 58240);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                productVideoInfo2 = productVideoInfo;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC4371k = player;
                function1 = actionHandler;
            }
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fm2.o1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27610u1.m82082E(productVideoInfo2, interfaceC4371k, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m82082E(ProductVideoInfo productVideoInfo, InterfaceC4371k interfaceC4371k, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m82081D(productVideoInfo, interfaceC4371k, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r6v17, types: [T, n0.i1] */
    /* renamed from: F */
    public static final void m82083F(@NotNull final Modifier modifier, @NotNull final String videourl, final ProductVideoInfo productVideoInfo, @NotNull final EnumC59952a aspectRatio, @NotNull final Function1<? super AbstractC27554c, Unit> actionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(videourl, "videourl");
        Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2101310990);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(videourl) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productVideoInfo) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(aspectRatio) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionHandler) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2101310990, i15, -1, "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselYoutubeVideoItem (ProductCarouselVideoItem.kt:216)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2012h.m7455b(Modifier.INSTANCE, aspectRatio.m187326b(), false, 2, null), "YoutubeVideoItem");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            interfaceC3048aMo12172C.mo12271u(767552477);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C53513x2.m167685f(EnumC27619x1.f101785e, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            objectRef.f160328d = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12271u(767617474);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new View.OnTouchListener() { // from class: fm2.t1
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return C27610u1.m82084G(view, motionEvent);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            View.OnTouchListener onTouchListener = (View.OnTouchListener) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Function1 function1 = new Function1() { // from class: fm2.h1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C27610u1.m82085H(objectRef, actionHandler, productVideoInfo, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC3048aMo12172C.mo12271u(767561430);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(productVideoInfo) | ((57344 & i15) == 16384);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function1() { // from class: fm2.i1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27610u1.m82086I(actionHandler, productVideoInfo, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C22460f0.m65613i(videourl, aspectRatio, true, modifier, function1, (Function1) objMo12199O3, onTouchListener, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 384 | ((i15 >> 6) & 112) | ((i15 << 9) & 7168), 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fm2.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27610u1.m82087J(modifier, videourl, productVideoInfo, aspectRatio, actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m82084G(android.view.View r4, android.view.MotionEvent r5) {
        /*
            int r0 = r5.getAction()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1c
            if (r0 == r2) goto L11
            r3 = 2
            if (r0 == r3) goto L1c
            r3 = 3
            if (r0 == r3) goto L11
            goto L23
        L11:
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
            r4.performClick()
            goto L23
        L1c:
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
        L23:
            r4.onTouchEvent(r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: fm2.C27610u1.m82084G(android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: H */
    public static final Unit m82085H(Ref.ObjectRef objectRef, Function1 function1, ProductVideoInfo productVideoInfo, boolean z14) {
        if (z14 && ((InterfaceC53449i1) objectRef.f160328d).getValue() == EnumC27619x1.f101785e) {
            function1.invoke(new AbstractC27554c.ProductGalleryVideoTracking(productVideoInfo != null ? C22464h0.m65647k(productVideoInfo) : null, "Single Image View", null, null, EnumC30365s.f113627e, 12, null));
            ((InterfaceC53449i1) objectRef.f160328d).setValue(EnumC27619x1.f101784d);
        } else if (!z14 && ((InterfaceC53449i1) objectRef.f160328d).getValue() == EnumC27619x1.f101784d) {
            function1.invoke(new AbstractC27554c.ProductGalleryVideoTracking(productVideoInfo != null ? C22464h0.m65646j(productVideoInfo) : null, "Single Image View", null, null, EnumC30365s.f113628f, 12, null));
            ((InterfaceC53449i1) objectRef.f160328d).setValue(EnumC27619x1.f101785e);
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m82086I(Function1 function1, ProductVideoInfo productVideoInfo, int i14) {
        function1.invoke(new AbstractC27554c.ProductGalleryVideoTracking(productVideoInfo != null ? C22464h0.m65645i(productVideoInfo) : null, "Single Image View", String.valueOf(i14), C22460f0.m65602C(i14), EnumC30365s.f113631i));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m82087J(Modifier modifier, String str, ProductVideoInfo productVideoInfo, EnumC59952a enumC59952a, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82083F(modifier, str, productVideoInfo, enumC59952a, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: L */
    public static final InterfaceC4223a.a m82089L(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C4225c.b bVarM19473c = new C4225c.b().m19473c(true);
        Intrinsics.checkNotNullExpressionValue(bVarM19473c, "setAllowCrossProtocolRedirects(...)");
        return new C4224b.a(context, bVarM19473c);
    }

    @NotNull
    /* renamed from: M */
    public static final EnumC59952a m82090M(EnumC46996bm enumC46996bm, @NotNull EnumC59952a ratioWhenUnsupported) {
        Intrinsics.checkNotNullParameter(ratioWhenUnsupported, "ratioWhenUnsupported");
        switch (enumC46996bm == null ? -1 : c.f101725b[enumC46996bm.ordinal()]) {
            case 1:
                return EnumC59952a.f238313f;
            case 2:
                return EnumC59952a.f238315h;
            case 3:
                return EnumC59952a.f238317j;
            case 4:
                return EnumC59952a.f238316i;
            case 5:
                return EnumC59952a.f238314g;
            case 6:
                return EnumC59952a.f238312e;
            default:
                return ratioWhenUnsupported;
        }
    }

    /* renamed from: N */
    public static /* synthetic */ EnumC59952a m82091N(EnumC46996bm enumC46996bm, EnumC59952a enumC59952a, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC59952a = EnumC59952a.f238316i;
        }
        return m82090M(enumC46996bm, enumC59952a);
    }

    /* renamed from: O */
    public static final float m82092O(@NotNull EnumC46996bm enumC46996bm) {
        Intrinsics.checkNotNullParameter(enumC46996bm, "<this>");
        switch (c.f101725b[enumC46996bm.ordinal()]) {
        }
        return 1.0f;
    }

    /* renamed from: o */
    public static final void m82107o(@NotNull final Modifier modifier, @NotNull final String videourl, final float f14, final ProductVideoInfo productVideoInfo, @NotNull final InterfaceC4371k player, @NotNull final Function1<? super AbstractC27554c, Unit> actionHandler, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(videourl, "videourl");
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1910534812);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(videourl) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productVideoInfo) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(player) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1910534812, i15, -1, "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselSelfHostedVideoItem (ProductCarouselVideoItem.kt:138)");
            }
            final boolean zM232451W = C73742t0.m232451W((EnumC43634c) interfaceC3048aMo12172C.mo12231e(C21585p.m63427h()));
            interfaceC3048aMo12172C.mo12271u(642060416);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(642062852);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(player);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: fm2.p1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27610u1.m82109q(player, interfaceC53449i1, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = (i15 >> 12) & 14;
            C90423g0.m167423c(player, (Function1) objMo12199O2, interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12271u(642077866);
            boolean zMo12274v = interfaceC3048aMo12172C.mo12274v(zM232451W);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53493s2.m167617d(new Function0() { // from class: fm2.q1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C27610u1.m82110r(zM232451W));
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(642090267);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(player);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new C22462g0(productVideoInfo, tracking, actionHandler);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            C22462g0 c22462g0 = (C22462g0) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7455b = C2012h.m7455b(modifier, f14, false, 2, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7455b);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            EGDSTeamVideoParams eGDSTeamVideoParams = new EGDSTeamVideoParams(videourl, false);
            EGDSTeamVideoCustomPlayerAttributes eGDSTeamVideoCustomPlayerAttributes = new EGDSTeamVideoCustomPlayerAttributes(((Number) interfaceC53426d3.getValue()).intValue(), Float.valueOf(f14), true, true, 1, new EGDSTeamSingleMediaItemConfig("1", m82089L(context), (C24023t.d) null, c22462g0, 4, (DefaultConstructorMarker) null), false, 64, null);
            interfaceC3048aMo12172C.mo12271u(-1810820351);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: fm2.r1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27610u1.m82111s((AbstractC36591b) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C29858v0.m88959Y(player, eGDSTeamVideoCustomPlayerAttributes, null, eGDSTeamVideoParams, null, true, null, (Function1) objMo12199O5, null, interfaceC3048aMo12172C, i16 | 12779520 | (EGDSTeamVideoCustomPlayerAttributes.f175759h << 3) | (EGDSTeamVideoParams.f175767c << 9), 340);
            interfaceC3048aMo12172C.mo12271u(-1810819399);
            if (m82113u(interfaceC53449i1)) {
                Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12802e(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2773l2.m10966b(null, 0L, 0.0f, 0L, 0, interfaceC3048aMo12172C, 0, 31);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fm2.s1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27610u1.m82112t(modifier, videourl, f14, productVideoInfo, player, actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final void m82108p(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: q */
    public static final InterfaceC53418c0 m82109q(InterfaceC4371k interfaceC4371k, InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        a aVar = new a(interfaceC53449i1);
        interfaceC4371k.mo20928C(aVar);
        return new b(interfaceC4371k, aVar);
    }

    /* renamed from: r */
    public static final int m82110r(boolean z14) {
        return z14 ? 0 : 3;
    }

    /* renamed from: s */
    public static final Unit m82111s(AbstractC36591b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m82112t(Modifier modifier, String str, float f14, ProductVideoInfo productVideoInfo, InterfaceC4371k interfaceC4371k, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m82107o(modifier, str, f14, productVideoInfo, interfaceC4371k, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final boolean m82113u(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: v */
    public static final void m82114v(@NotNull final Modifier modifier, @NotNull final ProductVideoInfo.Creator creator, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        Modifier.Companion companion;
        int i17;
        ProductImage productImage;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(creator, "creator");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-726103872);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(creator) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        int i18 = i15;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-726103872, i18, -1, "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselVideoCreatorInformation (ProductCarouselVideoItem.kt:313)");
            }
            ProductVideoCreator.ProfileImage profileImage = creator.getProductVideoCreator().getProfileImage();
            String url = (profileImage == null || (productImage = profileImage.getProductImage()) == null) ? null : productImage.getUrl();
            final boolean zM232451W = C73742t0.m232451W((EnumC43634c) interfaceC3048aMo12172C.mo12231e(C21585p.m63427h()));
            interfaceC3048aMo12172C.mo12271u(-233781589);
            boolean zMo12274v = interfaceC3048aMo12172C.mo12274v(zM232451W);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: fm2.g1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27610u1.m82115w(zM232451W);
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "videoCreatorInformation");
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-1096007540);
            if (url == null) {
                i16 = 0;
            } else {
                i16 = 0;
                C18407a.m45697b(new AbstractC75423c.b(new AbstractC62206h.Remote(url, false, null, false, 14, null), null, 2, null), EnumC75422b.f305395k, Modifier.INSTANCE, false, interfaceC3048aMo12172C, 432, 8);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion4 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, i16);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i16);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion4);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String authorName = creator.getProductVideoCreator().getAuthorName();
            interfaceC3048aMo12172C.mo12271u(816801855);
            if (authorName == null) {
                companion = companion4;
                i17 = i18;
            } else {
                companion = companion4;
                i17 = i18;
                C18465v0.m46468a(authorName, new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7352o(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(816811147);
            if (str != null) {
                C18465v0.m46468a(str, (AbstractC52073a) interfaceC53426d3.getValue(), C1998d1.m7352o(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), 0, 2, null, interfaceC3048aMo12172C, ((i17 >> 6) & 14) | 24576 | (AbstractC52073a.f208120e << 3), 40);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fm2.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27610u1.m82116x(modifier, creator, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final AbstractC52073a m82115w(boolean z14) {
        return z14 ? new AbstractC52073a.b(null, null, 0, null, 15, null) : new AbstractC52073a.a(null, null, 0, null, 15, null);
    }

    /* renamed from: x */
    public static final Unit m82116x(Modifier modifier, ProductVideoInfo.Creator creator, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82114v(modifier, creator, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m82117y(@NotNull final Modifier modifier, final ProductVideoInfo productVideoInfo, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Unit unit;
        EgdsPlainText egdsPlainText;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1944560527);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productVideoInfo) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1944560527, i15, -1, "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselVideoDescription (ProductCarouselVideoItem.kt:282)");
            }
            ProductVideoInfo.Creator creator = productVideoInfo != null ? productVideoInfo.getCreator() : null;
            interfaceC3048aMo12172C.mo12271u(-345973636);
            if (creator == null) {
                unit = null;
            } else {
                ProductVideoInfo.VideoDescription videoDescription = productVideoInfo.getVideoDescription();
                m82114v(modifier, creator, (videoDescription == null || (egdsPlainText = videoDescription.getEgdsPlainText()) == null) ? null : egdsPlainText.getText(), interfaceC3048aMo12172C, i15 & 14);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (unit == null) {
                ProductVideoInfo.VideoDescription videoDescription2 = productVideoInfo != null ? productVideoInfo.getVideoDescription() : null;
                if (videoDescription2 != null) {
                    C27575j.m81946i(C3519q2.m15206a(modifier, "paidContent"), videoDescription2.getEgdsPlainText().getText(), interfaceC3048aMo12172C, 0);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fm2.k1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27610u1.m82118z(modifier, productVideoInfo, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m82118z(Modifier modifier, ProductVideoInfo productVideoInfo, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82117y(modifier, productVideoInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
