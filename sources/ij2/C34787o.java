package ij2;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6422c;
import com.expedia.android.maps.api.configuration.DefaultTileServerConfiguration;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import du3.C23268a;
import hb3.C31810g;
import ij2.C34787o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jj2.C37003b;
import jj2.C37004c;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.C76969y1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lj2.C44106o;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import od0.VideoExperienceCarousalQuery;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import pz2.InterfaceC61717d;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qd0.VideoExperienceAnalyticEventV2Fragment;
import qd0.VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
import qe3.C62285a;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68042r;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import ve3.EGDSTeamVideoGestureAccessibilityData;
import ve3.MoreOptionControls;
import ve3.PagingControls;
import ve3.VideoControls;
import w12.EnumC78671a;
import xa3.C81911b;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: ImmersiveView.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a[\u0010\u000e\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0010\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a_\u0010\u0019\u001a<\u00128\u00126\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f\u0018\u00010\u0018\u0012\u0004\u0012\u00020\f0\u00160\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a3\u0010#\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$¨\u0006+²\u0006\f\u0010%\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010&\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010'\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010(\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\f\u0010*\u001a\u00020)8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "Lod0/a$u0;", "videoItems", "Lod0/a$g;", "travelShopLogo", "", "creatorHandle", "", "pageIndexClicked", "helperScreenUrl", "helperScreenText", "Lkotlin/Function0;", "", "onDismiss", "t", "(Ljava/util/List;Lod0/a$g;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "h", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Landroid/content/SharedPreferences;", "sharedPreferences", "I", "(Landroid/content/SharedPreferences;)V", "Lkotlin/Function4;", "", "Lkotlin/Function1;", "J", "(Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/a;I)Ljava/util/List;", "videoElement", "Lve3/a;", "G", "(Lod0/a$u0;)Lve3/a;", "prev", "current", "Ltz2/v;", "tracking", "H", "(IILjava/util/List;Ltz2/v;)V", "currentVideoIndex", "showHelper", "isDismissed", "startFadeOut", "", "alpha", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ij2.o */
/* loaded from: classes2.dex */
public final class C34787o {

    /* compiled from: ImmersiveView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.ImmersiveViewKt$HelperScreen$1$1", m123675f = "ImmersiveView.kt", m123676l = {305}, m123677m = "invokeSuspend")
    /* renamed from: ij2.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f132200d;

        /* renamed from: e */
        public final /* synthetic */ SharedPreferences f132201e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f132202f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f132203g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f132204h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedPreferences sharedPreferences, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f132201e = sharedPreferences;
            this.f132202f = interfaceC53449i1;
            this.f132203g = interfaceC53449i12;
            this.f132204h = interfaceC53449i13;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f132201e, this.f132202f, this.f132203g, this.f132204h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f132200d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (C34787o.m103606s(this.f132202f) && !C34787o.m103597j(this.f132203g)) {
                    this.f132200d = 1;
                    if (C84143y0.m264760b(DefaultTileServerConfiguration.timeout, this) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C34787o.m103600m(this.f132204h, true);
            SharedPreferences sharedPreferences = this.f132201e;
            Intrinsics.m123812g(sharedPreferences);
            C34787o.m103586I(sharedPreferences);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ImmersiveView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ij2.o$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ View f132205d;

        /* renamed from: e */
        public final /* synthetic */ List<VideoExperienceCarousalQuery.VideoElement> f132206e;

        /* renamed from: f */
        public final /* synthetic */ String f132207f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC61717d f132208g;

        /* renamed from: h */
        public final /* synthetic */ int f132209h;

        /* renamed from: i */
        public final /* synthetic */ Function2<Integer, Integer, Unit> f132210i;

        /* renamed from: j */
        public final /* synthetic */ String f132211j;

        /* renamed from: k */
        public final /* synthetic */ String f132212k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC61717d f132213l;

        /* renamed from: m */
        public final /* synthetic */ VideoExperienceCarousalQuery.BrandLogo f132214m;

        /* renamed from: n */
        public final /* synthetic */ C3143y f132215n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC53434f1 f132216o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC74590v f132217p;

        /* renamed from: q */
        public final /* synthetic */ C37004c f132218q;

        /* renamed from: r */
        public final /* synthetic */ Function0<Unit> f132219r;

        /* compiled from: ImmersiveView.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.ImmersiveViewKt$ImmersiveView$2$2$1", m123675f = "ImmersiveView.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: ij2.o$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f132220d;

            /* renamed from: e */
            public final /* synthetic */ C3143y f132221e;

            /* renamed from: f */
            public final /* synthetic */ View f132222f;

            /* renamed from: g */
            public final /* synthetic */ List<VideoExperienceCarousalQuery.VideoElement> f132223g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53434f1 f132224h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3143y c3143y, View view, List<VideoExperienceCarousalQuery.VideoElement> list, InterfaceC53434f1 interfaceC53434f1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f132221e = c3143y;
                this.f132222f = view;
                this.f132223g = list;
                this.f132224h = interfaceC53434f1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f132221e, this.f132222f, this.f132223g, this.f132224h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f132220d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f132221e.m13095g();
                View view = this.f132222f;
                String actionAccessibility = this.f132223g.get(C34787o.m103609v(this.f132224h)).getImmersiveViewElement().getActionAccessibility();
                if (actionAccessibility == null) {
                    actionAccessibility = "";
                }
                view.announceForAccessibility(actionAccessibility);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"ij2/o$b$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ij2.o$b$b, reason: collision with other inner class name */
        public static final class C89804b implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ SharedPreferences f132225a;

            /* renamed from: b */
            public final /* synthetic */ SharedPreferences.OnSharedPreferenceChangeListener f132226b;

            public C89804b(SharedPreferences sharedPreferences, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
                this.f132225a = sharedPreferences;
                this.f132226b = onSharedPreferenceChangeListener;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f132225a.unregisterOnSharedPreferenceChangeListener(this.f132226b);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(View view, List<VideoExperienceCarousalQuery.VideoElement> list, String str, InterfaceC61717d interfaceC61717d, int i14, Function2<? super Integer, ? super Integer, Unit> function2, String str2, String str3, InterfaceC61717d interfaceC61717d2, VideoExperienceCarousalQuery.BrandLogo brandLogo, C3143y c3143y, InterfaceC53434f1 interfaceC53434f1, InterfaceC74590v interfaceC74590v, C37004c c37004c, Function0<Unit> function0) {
            this.f132205d = view;
            this.f132206e = list;
            this.f132207f = str;
            this.f132208g = interfaceC61717d;
            this.f132209h = i14;
            this.f132210i = function2;
            this.f132211j = str2;
            this.f132212k = str3;
            this.f132213l = interfaceC61717d2;
            this.f132214m = brandLogo;
            this.f132215n = c3143y;
            this.f132216o = interfaceC53434f1;
            this.f132217p = interfaceC74590v;
            this.f132218q = c37004c;
            this.f132219r = function0;
        }

        /* renamed from: C */
        public static final InterfaceC53418c0 m103614C(final SharedPreferences sharedPreferences, final InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: ij2.v
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences2, String str) {
                    C34787o.b.m103615D(interfaceC53449i1, sharedPreferences, sharedPreferences2, str);
                }
            };
            sharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return new C89804b(sharedPreferences, onSharedPreferenceChangeListener);
        }

        /* renamed from: D */
        public static final void m103615D(InterfaceC53449i1 interfaceC53449i1, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, String str) {
            if (str != null && str.hashCode() == 543290973 && str.equals("isAccessibilityEnabled")) {
                interfaceC53449i1.setValue(Boolean.valueOf(sharedPreferences.getBoolean(str, false)));
            }
        }

        /* renamed from: E */
        public static final Unit m103616E(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m103624v(List list, InterfaceC53434f1 interfaceC53434f1, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String accessibility = ((VideoExperienceCarousalQuery.VideoElement) list.get(C34787o.m103609v(interfaceC53434f1))).getImmersiveViewElement().getAccessibility();
            if (accessibility == null) {
                accessibility = "";
            }
            C77035t.m241632d0(semantics, accessibility);
            C77035t.m241598D0(semantics, true);
            C77035t.m241600E0(semantics, -1.0f);
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Unit m103625w(List list, InterfaceC53434f1 interfaceC53434f1, InterfaceC77038w semantics) {
            String closeAccessibility;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            VideoExperienceCarousalQuery.ImmersiveViewControls immersiveViewControls = ((VideoExperienceCarousalQuery.VideoElement) list.get(C34787o.m103609v(interfaceC53434f1))).getImmersiveViewElement().getImmersiveViewControls();
            if (immersiveViewControls == null || (closeAccessibility = immersiveViewControls.getCloseAccessibility()) == null) {
                closeAccessibility = "";
            }
            C77035t.m241632d0(semantics, closeAccessibility);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m103626x(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m103627y(InterfaceC74590v interfaceC74590v, List list, Function0 function0, InterfaceC53434f1 interfaceC53434f1, C37004c c37004c) {
            VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
            VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewItemClosed immersiveViewItemClosed;
            C68042r.m213549l(interfaceC74590v, C37003b.m110542b(((VideoExperienceCarousalQuery.VideoElement) list.get(C34787o.m103609v(interfaceC53434f1))).m179091b(), "VideoExperienceVideoClose"));
            VideoExperienceCarousalQuery.InteractionAnalyticsV21 interactionAnalyticsV2 = ((VideoExperienceCarousalQuery.VideoElement) list.get(C34787o.m103609v(interfaceC53434f1))).getInteractionAnalyticsV2();
            VideoExperienceAnalyticEventV2Fragment videoExperienceAnalyticEventV2Fragment = (interactionAnalyticsV2 == null || (videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment = interactionAnalyticsV2.getVideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment()) == null || (immersiveViewItemClosed = videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.getImmersiveViewItemClosed()) == null) ? null : immersiveViewItemClosed.getVideoExperienceAnalyticEventV2Fragment();
            if (videoExperienceAnalyticEventV2Fragment != null) {
                c37004c.m110555g("Travel Video", videoExperienceAnalyticEventV2Fragment.getPayload());
            }
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m103628r(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m103628r(InterfaceC3048a interfaceC3048a, int i14) {
            final InterfaceC53434f1 interfaceC53434f1;
            Unit unit;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(355869054, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.ImmersiveView.<anonymous> (ImmersiveView.kt:131)");
            }
            final List<VideoExperienceCarousalQuery.VideoElement> list = this.f132206e;
            String str = this.f132207f;
            InterfaceC61717d interfaceC61717d = this.f132208g;
            int i15 = this.f132209h;
            Function2<Integer, Integer, Unit> function2 = this.f132210i;
            String str2 = this.f132211j;
            String str3 = this.f132212k;
            InterfaceC61717d interfaceC61717d2 = this.f132213l;
            VideoExperienceCarousalQuery.BrandLogo brandLogo = this.f132214m;
            C3143y c3143y = this.f132215n;
            InterfaceC53434f1 interfaceC53434f12 = this.f132216o;
            final InterfaceC74590v interfaceC74590v = this.f132217p;
            final C37004c c37004c = this.f132218q;
            final Function0<Unit> function0 = this.f132219r;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C62285a.m194036c(C34787o.m103587J(list, str, interfaceC3048a2, 0), i15, !interfaceC61717d.isControl(), C34787o.m103584G(list.get(0)), null, function2, interfaceC3048a2, EGDSTeamVideoGestureAccessibilityData.f317120d << 9, 16);
            InterfaceC53426d3<Boolean> interfaceC53426d3M94419b = C31810g.m94419b(interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(-109479862);
            if (!interfaceC53426d3M94419b.getValue().booleanValue()) {
                C34787o.m103595h(str2, str3, interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            final SharedPreferences sharedPreferences = ((Context) interfaceC3048a2.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getSharedPreferences("accessibilityPreference", 0);
            boolean z14 = sharedPreferences.getBoolean("isAccessibilityEnabled", false);
            interfaceC3048a2.mo12271u(-109465715);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.valueOf(z14), null, 2, null);
                interfaceC3048a2.mo12187I(interfaceC53449i1M167685f);
                objMo12199O = interfaceC53449i1M167685f;
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a2.mo12262r();
            Unit unit2 = Unit.f159932a;
            interfaceC3048a2.mo12271u(-109462137);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(sharedPreferences);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ij2.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34787o.b.m103614C(sharedPreferences, interfaceC53449i1, (C53423d0) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167423c(unit2, (Function1) objMo12199O2, interfaceC3048a2, 6);
            boolean z15 = !((Boolean) interfaceC53449i1.getValue()).booleanValue() && interfaceC61717d2.isVariant1();
            interfaceC3048a2.mo12271u(-109438297);
            if (z15 && brandLogo != null) {
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, 1, null), "ImmersiveVideoTravelShopLogo");
                interfaceC3048a2.mo12271u(-109430120);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (objMo12199O3 == companion4.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: ij2.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34787o.b.m103616E((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM6657c = FocusableKt.m6657c(C77028m.m241495c(modifierM15206a, (Function1) objMo12199O3), false, null, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12810m(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM6657c);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                InterfaceC3070c.b bVarM12804g = companion2.m12804g();
                Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48493w5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a2, 48);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7352o);
                Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                VideoExperienceCarousalQuery.OnMark onMark = brandLogo.getBrand().getOnMark();
                Integer numM195972m = C62963h.m195972m((onMark != null ? onMark.getToken() : null) + "__always_light", CarConstants.KEY_MARK, interfaceC3048a2, 48, 0);
                Intrinsics.m123812g(numM195972m);
                C18430g0.m45932a(numM195972m.intValue(), null, null, interfaceC3048a2, 0, 6);
                interfaceC3048a2 = interfaceC3048a;
                C18465v0.m46468a(brandLogo.getSubTitle(), new AbstractC52073a.b(null, EnumC52075c.f208141l, 0, null, 13, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.b.f208126f << 3, 60);
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12244l();
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM13102a = C3144z.m13102a(C3274k.m13892a(companion, 1.0f), c3143y);
            interfaceC3048a2.mo12271u(-109385903);
            boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(list);
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion4.m12453a()) {
                interfaceC53434f1 = interfaceC53434f12;
                objMo12199O4 = new Function1() { // from class: ij2.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34787o.b.m103624v(list, interfaceC53434f1, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O4);
            } else {
                interfaceC53434f1 = interfaceC53434f12;
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM6657c2 = FocusableKt.m6657c(C77028m.m241497e(modifierM13102a, true, (Function1) objMo12199O4), true, null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h3 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a2, modifierM6657c2);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a4);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12812o());
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM6657c3 = FocusableKt.m6657c(C3519q2.m15206a(C1882e.m6778d(C2043r1.m7587v(C3080h.m12843a(C1998d1.m7352o(modifierMo7508d, c18518c.m48136D5(interfaceC3048a2, i16), c18518c.m48477u5(interfaceC3048a2, i16), 0.0f, 0.0f, 12, null), C2329e.m8723g()), c18518c.m48412m4(interfaceC3048a2, i16)), C18516a.f60310a.m47842q5(interfaceC3048a2, C18516a.f60311b), null, 2, null), "ImmersiveViewCloseIcon"), true, null, 2, null);
            interfaceC3048a2.mo12271u(-1957226779);
            boolean zMo12203Q3 = interfaceC3048a2.mo12203Q(list);
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (zMo12203Q3 || objMo12199O5 == companion4.m12453a()) {
                objMo12199O5 = new Function1() { // from class: ij2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34787o.b.m103625w(list, interfaceC53434f1, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O5);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM6657c3, false, (Function1) objMo12199O5, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h4 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a5 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a2, modifierM241498f);
            Function0<InterfaceC3377c> function0M14357a5 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a5);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7207h4, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion3.m14358b();
            if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
            }
            C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion3.m14362f());
            Modifier modifierMo7508d2 = c2024l.mo7508d(companion, companion2.m12802e());
            interfaceC3048a2.mo12271u(-1301521770);
            Object objMo12199O6 = interfaceC3048a2.mo12199O();
            if (objMo12199O6 == companion4.m12453a()) {
                objMo12199O6 = new Function1() { // from class: ij2.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34787o.b.m103626x((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O6);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM6657c4 = FocusableKt.m6657c(C77028m.m241495c(modifierMo7508d2, (Function1) objMo12199O6), false, null, 2, null);
            interfaceC3048a2.mo12271u(-1301517435);
            boolean zMo12203Q4 = interfaceC3048a2.mo12203Q(interfaceC74590v) | interfaceC3048a2.mo12203Q(list) | interfaceC3048a2.mo12203Q(c37004c) | interfaceC3048a2.mo12268t(function0);
            Object objMo12199O7 = interfaceC3048a2.mo12199O();
            if (zMo12203Q4 || objMo12199O7 == companion4.m12453a()) {
                unit = unit2;
                final InterfaceC53434f1 interfaceC53434f13 = interfaceC53434f1;
                Function0 function02 = new Function0() { // from class: ij2.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34787o.b.m103627y(interfaceC74590v, list, function0, interfaceC53434f13, c37004c);
                    }
                };
                interfaceC3048a2.mo12187I(function02);
                objMo12199O7 = function02;
            } else {
                unit = unit2;
            }
            interfaceC3048a2.mo12262r();
            C18470y.m46502c(C18522g.f60324a.m48569q(interfaceC3048a2, C18522g.f60325b), EnumC59867a.f237977h, Color.INSTANCE.m13139i(), C2258n.m8471d(modifierM6657c4, false, null, null, (Function0) objMo12199O7, 7, null), null, interfaceC3048a2, 432, 16);
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12271u(-373017427);
            boolean zMo12203Q5 = interfaceC3048a2.mo12203Q(this.f132205d) | interfaceC3048a2.mo12203Q(this.f132206e);
            C3143y c3143y2 = this.f132215n;
            View view = this.f132205d;
            List<VideoExperienceCarousalQuery.VideoElement> list2 = this.f132206e;
            InterfaceC53434f1 interfaceC53434f14 = this.f132216o;
            Object objMo12199O8 = interfaceC3048a2.mo12199O();
            if (zMo12203Q5 || objMo12199O8 == companion4.m12453a()) {
                a aVar = new a(c3143y2, view, list2, interfaceC53434f14, null);
                interfaceC3048a2.mo12187I(aVar);
                objMo12199O8 = aVar;
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O8, interfaceC3048a2, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ImmersiveView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ij2.o$c */
    public static final class c implements Function6<Boolean, Boolean, Function0<? extends Unit>, Function1<? super Boolean, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ VideoExperienceCarousalQuery.VideoElement f132227d;

        /* renamed from: e */
        public final /* synthetic */ String f132228e;

        public c(VideoExperienceCarousalQuery.VideoElement videoElement, String str) {
            this.f132227d = videoElement;
            this.f132228e = str;
        }

        /* renamed from: a */
        public final void m103629a(boolean z14, boolean z15, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12274v(z14) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i14 & 48) == 0) {
                i15 |= interfaceC3048a.mo12274v(z15) ? 32 : 16;
            }
            if ((i14 & 384) == 0) {
                i15 |= interfaceC3048a.mo12203Q(function0) ? 256 : 128;
            }
            if ((i14 & 3072) == 0) {
                i15 |= interfaceC3048a.mo12203Q(function1) ? 2048 : 1024;
            }
            if ((i15 & 9363) == 9362 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1180585267, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.videoPlayerWrappers.<anonymous>.<anonymous> (ImmersiveView.kt:374)");
            }
            int i16 = i15 << 12;
            C44106o.m138602q(this.f132227d, this.f132228e, null, false, z14, z15, function0, function1, interfaceC3048a, (57344 & i16) | 3072 | (458752 & i16) | (3670016 & i16) | (i16 & 29360128), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function6
        /* renamed from: p */
        public /* bridge */ /* synthetic */ Unit mo10115p(Boolean bool, Boolean bool2, Function0<? extends Unit> function0, Function1<? super Boolean, ? extends Unit> function1, InterfaceC3048a interfaceC3048a, Integer num) {
            m103629a(bool.booleanValue(), bool2.booleanValue(), function0, function1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: G */
    public static final EGDSTeamVideoGestureAccessibilityData m103584G(VideoExperienceCarousalQuery.VideoElement videoElement) {
        VideoExperienceCarousalQuery.VideoControls videoControls;
        String videoPlayingAccessibility;
        VideoExperienceCarousalQuery.VideoControls videoControls2;
        String videoPausedAccessibility;
        VideoExperienceCarousalQuery.VideoControls videoControls3;
        String soundOnAccessibility;
        VideoExperienceCarousalQuery.VideoControls videoControls4;
        String soundOffAccessibility;
        VideoExperienceCarousalQuery.VideoControls videoControls5;
        String moreOptionsAccessibility;
        VideoExperienceCarousalQuery.VideoControls videoControls6;
        String accessibility;
        VideoExperienceCarousalQuery.PagingControls pagingControls;
        String previousDisabledAccessibility;
        VideoExperienceCarousalQuery.PagingControls pagingControls2;
        String previousAccessibility;
        VideoExperienceCarousalQuery.PagingControls pagingControls3;
        String nextDisabledAccessibility;
        VideoExperienceCarousalQuery.PagingControls pagingControls4;
        String nextAccessibility;
        VideoExperienceCarousalQuery.PagingControls pagingControls5;
        String accessibility2;
        VideoExperienceCarousalQuery.MoreOptionControls moreOptionControls;
        String showAccessibleControlsText;
        VideoExperienceCarousalQuery.MoreOptionControls moreOptionControls2;
        String showAccessibleControlsText2;
        VideoExperienceCarousalQuery.MoreOptionControls moreOptionControls3;
        String showAccessibility;
        VideoExperienceCarousalQuery.MoreOptionControls moreOptionControls4;
        String hideActionAccessibility;
        VideoExperienceCarousalQuery.MoreOptionControls moreOptionControls5;
        String hideAccessibleControlsText;
        VideoExperienceCarousalQuery.MoreOptionControls moreOptionControls6;
        String hideAccessibility;
        VideoExperienceCarousalQuery.MoreOptionControls moreOptionControls7;
        String closeAccessibility;
        VideoExperienceCarousalQuery.ImmersiveViewControls immersiveViewControls = videoElement.getImmersiveViewElement().getImmersiveViewControls();
        MoreOptionControls moreOptionControls8 = new MoreOptionControls((immersiveViewControls == null || (moreOptionControls7 = immersiveViewControls.getMoreOptionControls()) == null || (closeAccessibility = moreOptionControls7.getCloseAccessibility()) == null) ? "" : closeAccessibility, (immersiveViewControls == null || (moreOptionControls3 = immersiveViewControls.getMoreOptionControls()) == null || (showAccessibility = moreOptionControls3.getShowAccessibility()) == null) ? "" : showAccessibility, (immersiveViewControls == null || (moreOptionControls2 = immersiveViewControls.getMoreOptionControls()) == null || (showAccessibleControlsText2 = moreOptionControls2.getShowAccessibleControlsText()) == null) ? "" : showAccessibleControlsText2, (immersiveViewControls == null || (moreOptionControls = immersiveViewControls.getMoreOptionControls()) == null || (showAccessibleControlsText = moreOptionControls.getShowAccessibleControlsText()) == null) ? "" : showAccessibleControlsText, (immersiveViewControls == null || (moreOptionControls6 = immersiveViewControls.getMoreOptionControls()) == null || (hideAccessibility = moreOptionControls6.getHideAccessibility()) == null) ? "" : hideAccessibility, (immersiveViewControls == null || (moreOptionControls5 = immersiveViewControls.getMoreOptionControls()) == null || (hideAccessibleControlsText = moreOptionControls5.getHideAccessibleControlsText()) == null) ? "" : hideAccessibleControlsText, (immersiveViewControls == null || (moreOptionControls4 = immersiveViewControls.getMoreOptionControls()) == null || (hideActionAccessibility = moreOptionControls4.getHideActionAccessibility()) == null) ? "" : hideActionAccessibility);
        PagingControls pagingControls6 = new PagingControls((immersiveViewControls == null || (pagingControls5 = immersiveViewControls.getPagingControls()) == null || (accessibility2 = pagingControls5.getAccessibility()) == null) ? "" : accessibility2, (immersiveViewControls == null || (pagingControls2 = immersiveViewControls.getPagingControls()) == null || (previousAccessibility = pagingControls2.getPreviousAccessibility()) == null) ? "" : previousAccessibility, (immersiveViewControls == null || (pagingControls = immersiveViewControls.getPagingControls()) == null || (previousDisabledAccessibility = pagingControls.getPreviousDisabledAccessibility()) == null) ? "" : previousDisabledAccessibility, (immersiveViewControls == null || (pagingControls4 = immersiveViewControls.getPagingControls()) == null || (nextAccessibility = pagingControls4.getNextAccessibility()) == null) ? "" : nextAccessibility, (immersiveViewControls == null || (pagingControls3 = immersiveViewControls.getPagingControls()) == null || (nextDisabledAccessibility = pagingControls3.getNextDisabledAccessibility()) == null) ? "" : nextDisabledAccessibility);
        String str = (immersiveViewControls == null || (videoControls6 = immersiveViewControls.getVideoControls()) == null || (accessibility = videoControls6.getAccessibility()) == null) ? "" : accessibility;
        String str2 = (immersiveViewControls == null || (videoControls5 = immersiveViewControls.getVideoControls()) == null || (moreOptionsAccessibility = videoControls5.getMoreOptionsAccessibility()) == null) ? "" : moreOptionsAccessibility;
        String str3 = (immersiveViewControls == null || (videoControls4 = immersiveViewControls.getVideoControls()) == null || (soundOffAccessibility = videoControls4.getSoundOffAccessibility()) == null) ? "" : soundOffAccessibility;
        String str4 = (immersiveViewControls == null || (videoControls3 = immersiveViewControls.getVideoControls()) == null || (soundOnAccessibility = videoControls3.getSoundOnAccessibility()) == null) ? "" : soundOnAccessibility;
        return new EGDSTeamVideoGestureAccessibilityData(moreOptionControls8, new VideoControls(str, (immersiveViewControls == null || (videoControls = immersiveViewControls.getVideoControls()) == null || (videoPlayingAccessibility = videoControls.getVideoPlayingAccessibility()) == null) ? "" : videoPlayingAccessibility, (immersiveViewControls == null || (videoControls2 = immersiveViewControls.getVideoControls()) == null || (videoPausedAccessibility = videoControls2.getVideoPausedAccessibility()) == null) ? "" : videoPausedAccessibility, str4, str3, str2), pagingControls6);
    }

    /* renamed from: H */
    public static final void m103585H(int i14, int i15, @NotNull List<VideoExperienceCarousalQuery.VideoElement> videoItems, @NotNull InterfaceC74590v tracking) {
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ScrollDown scrollDown;
        int i16;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment2;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ScrollUp scrollUp;
        Intrinsics.checkNotNullParameter(videoItems, "videoItems");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        C37004c c37004c = new C37004c(tracking);
        VideoExperienceCarousalQuery.VideoElement videoElement = videoItems.get(i14);
        int i17 = i15 - i14;
        VideoExperienceAnalyticEventV2Fragment videoExperienceAnalyticEventV2Fragment = null;
        if (i17 == 1 || (i16 = i14 - i15) == videoItems.size() - 1) {
            C68042r.m213549l(tracking, C37003b.m110542b(videoElement.m179091b(), "VideoExperienceVideoNextSwipe"));
            VideoExperienceCarousalQuery.InteractionAnalyticsV21 interactionAnalyticsV2 = videoItems.get(i15).getInteractionAnalyticsV2();
            if (interactionAnalyticsV2 != null && (videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment = interactionAnalyticsV2.getVideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment()) != null && (scrollDown = videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.getScrollDown()) != null) {
                videoExperienceAnalyticEventV2Fragment = scrollDown.getVideoExperienceAnalyticEventV2Fragment();
            }
            if (videoExperienceAnalyticEventV2Fragment != null) {
                c37004c.m110563o("Travel Video", videoExperienceAnalyticEventV2Fragment.getPayload());
                return;
            }
            return;
        }
        if (i16 == 1 || i17 == videoItems.size() - 1) {
            C68042r.m213549l(tracking, C37003b.m110542b(videoElement.m179091b(), "VideoExperienceVideoPreviousSwipe"));
            VideoExperienceCarousalQuery.InteractionAnalyticsV21 interactionAnalyticsV22 = videoItems.get(i15).getInteractionAnalyticsV2();
            if (interactionAnalyticsV22 != null && (videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment2 = interactionAnalyticsV22.getVideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment()) != null && (scrollUp = videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment2.getScrollUp()) != null) {
                videoExperienceAnalyticEventV2Fragment = scrollUp.getVideoExperienceAnalyticEventV2Fragment();
            }
            if (videoExperienceAnalyticEventV2Fragment != null) {
                c37004c.m110563o("Travel Video", videoExperienceAnalyticEventV2Fragment.getPayload());
            }
        }
    }

    /* renamed from: I */
    public static final void m103586I(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("helperScreenViewed", true);
        editorEdit.apply();
    }

    /* renamed from: J */
    public static final List<Function6<Boolean, Boolean, Function0<Unit>, Function1<? super Boolean, Unit>, InterfaceC3048a, Integer, Unit>> m103587J(List<VideoExperienceCarousalQuery.VideoElement> list, String str, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1802595632);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1802595632, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.videoPlayerWrappers (ImmersiveView.kt:371)");
        }
        List<VideoExperienceCarousalQuery.VideoElement> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(C76975c.m241308e(1180585267, true, new c((VideoExperienceCarousalQuery.VideoElement) it.next(), str), interfaceC3048a, 54));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    /* renamed from: h */
    public static final void m103595h(final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Object aVar;
        DefaultConstructorMarker defaultConstructorMarker;
        final InterfaceC53449i1 interfaceC53449i1;
        int i16;
        final InterfaceC53449i1 interfaceC53449i12;
        final InterfaceC53449i1 interfaceC53449i13;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(252985039);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(252985039, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.HelperScreen (ImmersiveView.kt:279)");
            }
            boolean zIsControl = ((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322547n2.getId()).isControl();
            final SharedPreferences sharedPreferences = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getSharedPreferences("immersiveViewHelperScreenPreferences", 0);
            boolean z14 = sharedPreferences.getBoolean("helperScreenViewed", false);
            interfaceC3048aMo12172C.mo12271u(1033840108);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf((z14 || zIsControl) ? false : true), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1033843173);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i15 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1033845061);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i16 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            float f14 = m103599l(interfaceC53449i16) ? 0.0f : 1.0f;
            C76969y1 c76969y1M240974n = C76914j.m240974n(1000, 0, null, 6, null);
            interfaceC3048aMo12172C.mo12271u(1033851743);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: ij2.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34787o.m103601n(interfaceC53449i16, interfaceC53449i14, ((Float) obj).floatValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function1 function1 = (Function1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            final InterfaceC53426d3<Float> interfaceC53426d3M240890d = C76886c.m240890d(f14, c76969y1M240974n, 0.0f, "FadeOutHelperScreen", function1, interfaceC3048a2, 27696, 4);
            Boolean boolValueOf = Boolean.valueOf(m103597j(interfaceC53449i15));
            interfaceC3048a2.mo12271u(1033857510);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(sharedPreferences);
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                defaultConstructorMarker = null;
                interfaceC53449i1 = interfaceC53449i14;
                i16 = 1;
                aVar = new a(sharedPreferences, interfaceC53449i1, interfaceC53449i15, interfaceC53449i16, null);
                interfaceC53449i12 = interfaceC53449i15;
                interfaceC53449i13 = interfaceC53449i16;
                interfaceC3048a2.mo12187I(aVar);
            } else {
                defaultConstructorMarker = null;
                interfaceC53449i12 = interfaceC53449i15;
                interfaceC53449i1 = interfaceC53449i14;
                i16 = 1;
                aVar = objMo12199O5;
                interfaceC53449i13 = interfaceC53449i16;
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) aVar, interfaceC3048a2, 0);
            if (m103606s(interfaceC53449i1)) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048a2.mo12271u(1033865785);
                boolean zMo12268t = interfaceC3048a2.mo12268t(interfaceC53426d3M240890d);
                Object objMo12199O6 = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: ij2.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34787o.m103603p(interfaceC53426d3M240890d, (InterfaceC3247z0) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O6);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM13758a = C3244y0.m13758a(companion2, (Function1) objMo12199O6);
                interfaceC3048a2.mo12271u(1033867635);
                boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(sharedPreferences);
                Object objMo12199O7 = interfaceC3048a2.mo12199O();
                if (zMo12203Q2 || objMo12199O7 == companion.m12453a()) {
                    objMo12199O7 = new Function0() { // from class: ij2.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C34787o.m103604q(sharedPreferences, interfaceC53449i13, interfaceC53449i12, interfaceC53449i1);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O7);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM8471d = C2258n.m8471d(modifierM13758a, false, null, null, (Function0) objMo12199O7, 7, null);
                InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM8471d);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C81911b.m259384a(AbstractC6422c.c.f33429a, C3519q2.m15206a(C2043r1.m7571f(companion2, 0.0f, i16, defaultConstructorMarker), "HelperScreenScrim"), null, interfaceC3048a2, AbstractC6422c.c.f33430b | 48, 4);
                Modifier modifierM7571f = C2043r1.m7571f(companion2, 0.0f, i16, defaultConstructorMarker);
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion3.m12802e(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7571f);
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion3.m12804g(), interfaceC3048a2, 48);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, companion2);
                Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
                C2044s c2044s = C2044s.f10280a;
                float f15 = 230;
                C18399a0.m45666b(new AbstractC62206h.Remote(str2 == null ? "" : str2, false, null, false, 12, null), C3519q2.m15206a(companion2, "HelperScreenImage"), null, new AbstractC62205g.SizeValue(C42759h.m134762p(f15), C42759h.m134762p(f15), defaultConstructorMarker), EnumC62199a.f247572i, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a2, 1597488, 0, 8100);
                C18465v0.m46468a(str == null ? "Swipe up for more" : str, new AbstractC52073a.f(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null), C3519q2.m15206a(companion2, "HelperScreenText"), 0, 0, null, interfaceC3048a2, (AbstractC52073a.f.f208130f << 3) | 384, 56);
                interfaceC3048a2 = interfaceC3048a2;
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34787o.m103605r(str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final void m103596i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: j */
    public static final boolean m103597j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m103598k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final boolean m103599l(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: m */
    public static final void m103600m(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: n */
    public static final Unit m103601n(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, float f14) {
        if (m103599l(interfaceC53449i1)) {
            m103596i(interfaceC53449i12, false);
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final float m103602o(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: p */
    public static final Unit m103603p(InterfaceC53426d3 interfaceC53426d3, InterfaceC3247z0 graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.mo13162c(m103602o(interfaceC53426d3));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m103604q(SharedPreferences sharedPreferences, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13) {
        if (!m103599l(interfaceC53449i1)) {
            m103598k(interfaceC53449i12, true);
            m103600m(interfaceC53449i1, true);
            m103596i(interfaceC53449i13, false);
            Intrinsics.m123812g(sharedPreferences);
            m103586I(sharedPreferences);
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m103605r(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103595h(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final boolean m103606s(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016e  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m103607t(@org.jetbrains.annotations.NotNull final java.util.List<od0.VideoExperienceCarousalQuery.VideoElement> r20, final od0.VideoExperienceCarousalQuery.BrandLogo r21, @org.jetbrains.annotations.NotNull final java.lang.String r22, final int r23, final java.lang.String r24, final java.lang.String r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ij2.C34787o.m103607t(java.util.List, od0.a$g, java.lang.String, int, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m103608u() {
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final int m103609v(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: w */
    public static final Unit m103610w(List list, InterfaceC74590v interfaceC74590v, int i14, int i15) {
        m103585H(i14, i15, list, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m103611x(List list, VideoExperienceCarousalQuery.BrandLogo brandLogo, String str, int i14, String str2, String str3, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m103607t(list, brandLogo, str, i14, str2, str3, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
