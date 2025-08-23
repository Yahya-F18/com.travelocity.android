package kotlin;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18462u;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import ge.EgdsExpandoPeekFragment;
import ge.EgdsHeading;
import ge.EgdsStandardBadge;
import ij2.C34809z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jk1.C37031n;
import ke.HttpURI;
import ke.Image;
import ke.Mark;
import kotlin.C36761e6;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import ma3.C46540c;
import md0.VideoExperienceCarousalRequestInput;
import md0.i05;
import md0.um0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import na3.AbstractC53901a;
import oc3.ExpandoPeekLink;
import ok1.C57833a;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p176dc.AffiliateTravelerShopQuery;
import p226f1.InterfaceC26244f;
import p237fc.AffiliatesExpandoTextActionFragment;
import p237fc.AffiliatesImageCarousalItem;
import p237fc.AffiliatesTravelShopDestinationData;
import p237fc.EGDSImageCardFragment;
import p237fc.SuccessResponse;
import p307i2.C33529t;
import p378kc.AffiliatesAnalyticEvent;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesOutwardLinkAction;
import p378kc.AffiliatesPagingButton;
import p378kc.AffiliatesPagingNextAction;
import p378kc.AffiliatesPagingPrevAction;
import p378kc.AffiliatesSpannableExpandoTextFragment;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextLayoutResult;
import pz2.InterfaceC61717d;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qq1.C62931l;
import rz2.C66903q;
import s72.C68036l;
import tc3.EnumC72105i;
import tk1.C72895b;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75878a;
import uk1.C75879b;
import uk1.InterfaceC75880c;
import vj0.InterfaceC77835d;
import w12.EnumC78671a;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: AffiliatesTravelerShopCurrentPicks.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000e\u001a\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a5\u0010$\u001a\u00020\u00022\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b$\u0010%\u001a1\u0010(\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b(\u0010)\u001a3\u0010.\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/\u001a)\u00102\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010*2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001cH\u0003¢\u0006\u0004\b2\u00103\u001a9\u00109\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010,2\n\b\u0003\u00105\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u00107\u001a\u0002062\b\b\u0002\u00108\u001a\u000206H\u0007¢\u0006\u0004\b9\u0010:\u001a\u001d\u0010=\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>¨\u0006A²\u0006\u0016\u0010?\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010@\u001a\u00020;8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010'\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ldc/a$a;", "data", "", "c0", "(Ldc/a$a;Landroidx/compose/runtime/a;I)V", "Lkc/no;", "affiliatesSpannableExpandoTextFragment", "Landroidx/compose/ui/Modifier;", "modifier", "x", "(Lkc/no;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "Lfc/b6$j;", "creatorBioBadges", "V", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lfc/b6$c0;", "shopDetails", "S", "(Lfc/b6$c0;Landroidx/compose/runtime/a;I)V", "Lfc/b6$h;", "creator", "M", "(Lfc/b6$h;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lfc/b6$m;", "currentPicks", "I", "(Lfc/b6$m;Landroidx/compose/runtime/a;I)V", "Lfc/b6$u;", "items", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ltz2/v;", "tracking", "Landroid/content/Context;", "context", "A", "(Ljava/util/List;ILtz2/v;Landroid/content/Context;Landroidx/compose/runtime/a;I)V", "currentScrollPosition", "prevScrollPosition", "q0", "(IILfc/b6$m;Ltz2/v;)V", "Lfc/z0;", "fragment", "", "currentPickUrl", "r0", "(Lfc/z0;Ltz2/v;Landroid/content/Context;Ljava/lang/String;)V", "fragments", "item", "F", "(Lfc/z0;ILfc/b6$u;Landroidx/compose/runtime/a;I)V", PillElement.JSON_PROPERTY_LABEL, IconElement.JSON_PROPERTY_ICON, "Landroidx/compose/ui/graphics/Color;", OTUXParamsKeys.OT_UX_TEXT_COLOR, "backgroundColor", "X", "(Ljava/lang/String;Ljava/lang/Integer;JJLandroidx/compose/runtime/a;II)V", "", "value", "p0", "(Landroid/content/Context;Z)V", "filteredVideoIds", "isFiltered", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jj1.e6 */
/* loaded from: classes18.dex */
public final class C36761e6 {

    /* compiled from: AffiliatesTravelerShopCurrentPicks.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.e6$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f141256d;

        /* renamed from: e */
        public final /* synthetic */ int f141257e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f141258f;

        public a(String str, int i14, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f141256d = str;
            this.f141257e = i14;
            this.f141258f = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m110152h(int i14, InterfaceC53449i1 interfaceC53449i1, TextLayoutResult textLayoutResult) {
            Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
            if (textLayoutResult.m257703n() < i14 || !textLayoutResult.m257690D(i14 - 1)) {
                interfaceC53449i1.setValue(Boolean.FALSE);
            } else {
                interfaceC53449i1.setValue(Boolean.TRUE);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m110153g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1766411172, i14, -1, "com.eg.shareduicomponents.affiliate.BioDescription.<anonymous>.<anonymous>.<anonymous> (AffiliatesTravelerShopCurrentPicks.kt:223)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "AffiliatesCollapsedText");
            AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null);
            int iM99604b = C33529t.INSTANCE.m99604b();
            String str = this.f141256d;
            int i15 = this.f141257e;
            interfaceC3048a.mo12271u(-43483992);
            boolean zMo12283y = interfaceC3048a.mo12283y(this.f141257e);
            final int i16 = this.f141257e;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f141258f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: jj1.d6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36761e6.a.m110152h(i16, interfaceC53449i1, (TextLayoutResult) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(str, cVar, modifierM15206a, iM99604b, i15, (Function1) objMo12199O, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 3456, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m110153g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesTravelerShopCurrentPicks.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jj1.e6$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f141259d;

        public b(String str) {
            this.f141259d = str;
        }

        /* renamed from: a */
        public final void m110154a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1327414781, i14, -1, "com.eg.shareduicomponents.affiliate.BioDescription.<anonymous>.<anonymous>.<anonymous> (AffiliatesTravelerShopCurrentPicks.kt:239)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "AffiliatesExpandedText");
            C18465v0.m46468a(this.f141259d, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), modifierM15206a, 0, 0, null, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m110154a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesTravelerShopCurrentPicks.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jj1.e6$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesImageCarousalItem f141260d;

        /* renamed from: e */
        public final /* synthetic */ int f141261e;

        /* renamed from: f */
        public final /* synthetic */ SuccessResponse.Item f141262f;

        public c(AffiliatesImageCarousalItem affiliatesImageCarousalItem, int i14, SuccessResponse.Item item) {
            this.f141260d = affiliatesImageCarousalItem;
            this.f141261e = i14;
            this.f141262f = item;
        }

        /* renamed from: a */
        public final void m110155a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1960857258, i14, -1, "com.eg.shareduicomponents.affiliate.CurrentPickCard.<anonymous> (AffiliatesTravelerShopCurrentPicks.kt:474)");
            }
            C36761e6.m110086F(this.f141260d, this.f141261e, this.f141262f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m110155a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesTravelerShopCurrentPicks.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.AffiliatesTravelerShopCurrentPicksKt$CurrentPicks$1$1", m123675f = "AffiliatesTravelerShopCurrentPicks.kt", m123676l = {408}, m123677m = "invokeSuspend")
    /* renamed from: jj1.e6$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141263d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f141264e;

        /* renamed from: f */
        public final /* synthetic */ SuccessResponse.CurrentPicks f141265f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f141266g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f141267h;

        /* compiled from: AffiliatesTravelerShopCurrentPicks.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: jj1.e6$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ SuccessResponse.CurrentPicks f141268d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f141269e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53434f1 f141270f;

            public a(SuccessResponse.CurrentPicks currentPicks, InterfaceC74590v interfaceC74590v, InterfaceC53434f1 interfaceC53434f1) {
                this.f141268d = currentPicks;
                this.f141269e = interfaceC74590v;
                this.f141270f = interfaceC53434f1;
            }

            /* renamed from: a */
            public final Object m110158a(int i14, Continuation<? super Unit> continuation) {
                C36761e6.m110140q0(i14, C36761e6.m110090J(this.f141270f), this.f141268d, this.f141269e);
                C36761e6.m110091K(this.f141270f, i14);
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m110158a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(LazyListState lazyListState, SuccessResponse.CurrentPicks currentPicks, InterfaceC74590v interfaceC74590v, InterfaceC53434f1 interfaceC53434f1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f141264e = lazyListState;
            this.f141265f = currentPicks;
            this.f141266g = interfaceC74590v;
            this.f141267h = interfaceC53434f1;
        }

        /* renamed from: n */
        public static final int m110157n(LazyListState lazyListState) {
            return lazyListState.m7713o();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f141264e, this.f141265f, this.f141266g, this.f141267h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f141263d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final LazyListState lazyListState = this.f141264e;
                InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new Function0() { // from class: jj1.f6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C36761e6.d.m110157n(lazyListState));
                    }
                });
                a aVar = new a(this.f141265f, this.f141266g, this.f141267h);
                this.f141263d = 1;
                if (interfaceC5604iM167632s.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliatesTravelerShopCurrentPicks.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jj1.e6$e */
    public static final class e implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<SuccessResponse.Item> f141271d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f141272e;

        /* renamed from: f */
        public final /* synthetic */ Context f141273f;

        public e(List<SuccessResponse.Item> list, InterfaceC74590v interfaceC74590v, Context context) {
            this.f141271d = list;
            this.f141272e = interfaceC74590v;
            this.f141273f = context;
        }

        /* renamed from: a */
        public final void m110159a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1571462382, i15, -1, "com.eg.shareduicomponents.affiliate.CurrentPicks.<anonymous> (AffiliatesTravelerShopCurrentPicks.kt:433)");
            }
            C36761e6.m110081A(this.f141271d, i14, this.f141272e, this.f141273f, interfaceC3048a, i15 & 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m110159a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesTravelerShopCurrentPicks.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.AffiliatesTravelerShopCurrentPicksKt$TravelShopMidSection$1$1", m123675f = "AffiliatesTravelerShopCurrentPicks.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: jj1.e6$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141274d;

        /* renamed from: e */
        public /* synthetic */ Object f141275e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f141276f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f141277g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<List<String>> f141278h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC77835d interfaceC77835d, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<List<String>> interfaceC53449i12, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f141276f = interfaceC77835d;
            this.f141277g = interfaceC53449i1;
            this.f141278h = interfaceC53449i12;
        }

        /* renamed from: n */
        public static final Unit m110161n(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C72895b c72895b) {
            C36761e6.m110124i0(interfaceC53449i1, c72895b.getPayload().getIsFiltered());
            AffiliatesTravelShopDestinationData selectedFilterData = c72895b.getPayload().getSelectedFilterData();
            C36761e6.m110120g0(interfaceC53449i12, selectedFilterData != null ? selectedFilterData.m79743f() : null);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f141276f, this.f141277g, this.f141278h, continuation);
            fVar.f141275e = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f141274d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f141275e;
            InterfaceC77835d interfaceC77835d = this.f141276f;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f141277g;
            final InterfaceC53449i1<List<String>> interfaceC53449i12 = this.f141278h;
            Function1 function1 = new Function1() { // from class: jj1.g6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C36761e6.f.m110161n(interfaceC53449i1, interfaceC53449i12, (C72895b) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C72895b.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m110081A(final List<SuccessResponse.Item> list, final int i14, final InterfaceC74590v interfaceC74590v, final Context context, InterfaceC3048a interfaceC3048a, final int i15) {
        final List<SuccessResponse.Item> list2;
        int i16;
        AffiliatesImageCarousalItem.CardLinkAction cardLinkAction;
        AffiliatesOutwardLinkAction affiliatesOutwardLinkAction;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(886077544);
        if ((i15 & 6) == 0) {
            list2 = list;
            i16 = (interfaceC3048aMo12172C.mo12203Q(list2) ? 4 : 2) | i15;
        } else {
            list2 = list;
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(context) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(886077544, i16, -1, "com.eg.shareduicomponents.affiliate.CurrentPickCard (AffiliatesTravelerShopCurrentPicks.kt:445)");
            }
            final SuccessResponse.Item item = (SuccessResponse.Item) CollectionsKt.m123365x0(list, i14);
            if (item == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.j5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C36761e6.m110082B(list2, i14, interfaceC74590v, context, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final AffiliatesImageCarousalItem affiliatesImageCarousalItem = item.getAffiliatesImageCarousalItem();
            final String url = (affiliatesImageCarousalItem == null || (cardLinkAction = affiliatesImageCarousalItem.getCardLinkAction()) == null || (affiliatesOutwardLinkAction = cardLinkAction.getAffiliatesOutwardLinkAction()) == null) ? null : affiliatesOutwardLinkAction.getUrl();
            interfaceC3048aMo12172C.mo12271u(-632975072);
            Modifier modifierM7352o = i14 == list.size() - 1 ? C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null) : Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-632967941);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(item);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: jj1.k5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36761e6.m110083C(item, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6777c(C2043r1.m7574i(C2043r1.m7557A(modifierM241498f, C42759h.m134762p(c18518c.m48271U4(interfaceC3048aMo12172C, i17) - c18518c.m48516z4(interfaceC3048aMo12172C, i17))), C42759h.m134762p(257)), C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b), C2329e.m8720d(c18518c.m48128C5(interfaceC3048aMo12172C, i17))), "currentPicksItem_" + i14);
            interfaceC3048aMo12172C.mo12271u(-632951571);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(affiliatesImageCarousalItem) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12268t(url);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: jj1.l5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36761e6.m110084D(affiliatesImageCarousalItem, interfaceC74590v, context, url);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46020j(false, modifierM15206a, (Function0) objMo12199O2, null, null, false, false, false, null, null, C76975c.m241308e(1960857258, true, new c(affiliatesImageCarousalItem, i14, item), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6, 6, 1016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: jj1.m5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36761e6.m110085E(list, i14, interfaceC74590v, context, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m110082B(List list, int i14, InterfaceC74590v interfaceC74590v, Context context, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110081A(list, i14, interfaceC74590v, context, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m110083C(SuccessResponse.Item item, InterfaceC77038w semantics) {
        String titleHeadingAccessibilityLabel;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        AffiliatesImageCarousalItem affiliatesImageCarousalItem = item.getAffiliatesImageCarousalItem();
        if (affiliatesImageCarousalItem == null || (titleHeadingAccessibilityLabel = affiliatesImageCarousalItem.getTitleHeadingAccessibilityLabel()) == null) {
            titleHeadingAccessibilityLabel = "";
        }
        C77035t.m241632d0(semantics, titleHeadingAccessibilityLabel);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m110084D(AffiliatesImageCarousalItem affiliatesImageCarousalItem, InterfaceC74590v interfaceC74590v, Context context, String str) {
        m110142r0(affiliatesImageCarousalItem, interfaceC74590v, context, str);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m110085E(List list, int i14, InterfaceC74590v interfaceC74590v, Context context, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110081A(list, i14, interfaceC74590v, context, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m110086F(final AffiliatesImageCarousalItem affiliatesImageCarousalItem, final int i14, final SuccessResponse.Item item, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        String strM120543g;
        AffiliatesImageCarousalItem.Card card;
        AffiliatesImageCarousalItem.Card card2;
        EGDSImageCardFragment eGDSImageCardFragment;
        EGDSImageCardFragment.Image image;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1125199964);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(affiliatesImageCarousalItem) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(item) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1125199964, i16, -1, "com.eg.shareduicomponents.affiliate.CurrentPickImageAndTitles (AffiliatesTravelerShopCurrentPicks.kt:524)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Image image2 = (affiliatesImageCarousalItem == null || (card2 = affiliatesImageCarousalItem.getCard()) == null || (eGDSImageCardFragment = card2.getEGDSImageCardFragment()) == null || (image = eGDSImageCardFragment.getImage()) == null) ? null : image.getImage();
            if (image2 == null || (strM120543g = image2.m120543g()) == null) {
                strM120543g = "";
            }
            C18399a0.m45666b(new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null), C3519q2.m15206a(C2043r1.m7574i(companion, C42759h.m134762p(163)), "currentPicksImage_" + i14), null, null, EnumC62199a.f247568e, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1597440, 0, 8108);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17));
            interfaceC3048aMo12172C.mo12271u(-2136287420);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: jj1.t5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36761e6.m110087G((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7348k, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i17)), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            AffiliatesImageCarousalItem affiliatesImageCarousalItem2 = item.getAffiliatesImageCarousalItem();
            EGDSImageCardFragment eGDSImageCardFragment2 = (affiliatesImageCarousalItem2 == null || (card = affiliatesImageCarousalItem2.getCard()) == null) ? null : card.getEGDSImageCardFragment();
            String subTitle = eGDSImageCardFragment2 != null ? eGDSImageCardFragment2.getSubTitle() : null;
            interfaceC3048aMo12172C.mo12271u(1868926351);
            if (subTitle != null && !StringsKt.m130339n0(subTitle)) {
                C18465v0.m46468a(subTitle, new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(companion, "currentPicksPropertyName_" + i14), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            String title = eGDSImageCardFragment2 != null ? eGDSImageCardFragment2.getTitle() : null;
            interfaceC3048aMo12172C.mo12271u(1868940425);
            if (title != null && !StringsKt.m130339n0(title)) {
                C18465v0.m46468a(title, new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(companion, "currentPicksPropertyName_" + i14), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.u5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36761e6.m110088H(affiliatesImageCarousalItem, i14, item, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m110087G(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m110088H(AffiliatesImageCarousalItem affiliatesImageCarousalItem, int i14, SuccessResponse.Item item, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110086F(affiliatesImageCarousalItem, i14, item, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m110089I(final SuccessResponse.CurrentPicks currentPicks, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC53434f1 interfaceC53434f1;
        float fM48461s5;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1194277481);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(currentPicks) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1194277481, i15, -1, "com.eg.shareduicomponents.affiliate.CurrentPicks (AffiliatesTravelerShopCurrentPicks.kt:399)");
            }
            List<SuccessResponse.Item> listM79357a = currentPicks.m79357a();
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            interfaceC3048aMo12172C.mo12271u(-510874149);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-510871671);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(lazyListStateM7737c) | interfaceC3048aMo12172C.mo12203Q(currentPicks) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                interfaceC53434f1 = interfaceC53434f12;
                d dVar = new d(lazyListStateM7737c, currentPicks, interfaceC74590vM234673a, interfaceC53434f1, null);
                interfaceC3048aMo12172C.mo12187I(dVar);
                objMo12199O2 = dVar;
            } else {
                interfaceC53434f1 = interfaceC53434f12;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(lazyListStateM7737c, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "currentPicksSection"), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM48128C5 = c18518c.m48128C5(interfaceC3048aMo12172C, i16);
            if (m110090J(interfaceC53434f1) == 0) {
                interfaceC3048aMo12172C.mo12271u(1343452908);
                fM48461s5 = c18518c.m48144E5(interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1343518380);
                fM48461s5 = c18518c.m48461s5(interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C46540c.m146581f(listM79357a.size(), C1998d1.m7352o(modifierM7573h, fM48461s5, fM48128C5, 0.0f, 0.0f, 12, null), lazyListStateM7737c, AbstractC53901a.b.f216058b, null, false, null, null, null, null, C76975c.m241308e(1571462382, true, new e(listM79357a, interfaceC74590vM234673a, context), interfaceC3048aMo12172C, 54), interfaceC3048a2, (AbstractC53901a.b.f216059c << 9) | 196608, 6, 976);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.i5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36761e6.m110092L(currentPicks, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final int m110090J(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: K */
    public static final void m110091K(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: L */
    public static final Unit m110092L(SuccessResponse.CurrentPicks currentPicks, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110089I(currentPicks, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* renamed from: M */
    public static final void m110093M(final SuccessResponse.Creator creator, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC74590v interfaceC74590v;
        InterfaceC53449i1[] interfaceC53449i1Arr;
        String str;
        boolean z14;
        HttpURI httpURI;
        List<SuccessResponse.SocialPlatformLink> listM79349h;
        HttpURI httpURI2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(61875365);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(creator) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) != 18 || !interfaceC3048aMo12172C.mo12229d()) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(61875365, i15, -1, "com.eg.shareduicomponents.affiliate.ShareIcons (AffiliatesTravelerShopCurrentPicks.kt:337)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(369192971);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            String str2 = null;
            ?? r94 = 0;
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                InterfaceC53449i1[] interfaceC53449i1Arr2 = new InterfaceC53449i1[3];
                for (int i16 = 0; i16 < 3; i16++) {
                    interfaceC53449i1Arr2[i16] = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                }
                interfaceC3048aMo12172C.mo12187I(interfaceC53449i1Arr2);
                objMo12199O = interfaceC53449i1Arr2;
            }
            final InterfaceC53449i1[] interfaceC53449i1Arr3 = (InterfaceC53449i1[]) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            boolean z15 = true;
            if (creator != null && (listM79349h = creator.m79349h()) != null) {
                List<SuccessResponse.SocialPlatformLink> list = listM79349h;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Mark.Url url = ((SuccessResponse.SocialPlatformLink) it.next()).getMark().getMark().getUrl();
                        String value = (url == null || (httpURI2 = url.getHttpURI()) == null) ? null : httpURI2.getValue();
                        if (value != null && value.length() != 0) {
                            z15 = false;
                            break;
                        }
                    }
                }
            }
            interfaceC3048aMo12172C.mo12271u(369198556);
            if (!z15) {
                List<SuccessResponse.SocialPlatformLink> listM79349h2 = creator != null ? creator.m79349h() : null;
                if (listM79349h2 != null && !listM79349h2.isEmpty()) {
                    interfaceC3048aMo12172C.mo12262r();
                    C2008g c2008g = C2008g.f10113a;
                    float fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b);
                    InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7435p(fM48120B5, companion.m12808k()), companion.m12809l(), interfaceC3048aMo12172C, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    List<SuccessResponse.SocialPlatformLink> listM79349h3 = creator != null ? creator.m79349h() : null;
                    interfaceC3048aMo12172C.mo12271u(272838496);
                    if (listM79349h3 != null) {
                        final int i17 = 0;
                        for (Object obj : listM79349h3) {
                            int i18 = i17 + 1;
                            if (i17 < 0) {
                                C41063f.m123537x();
                            }
                            final SuccessResponse.SocialPlatformLink socialPlatformLink = (SuccessResponse.SocialPlatformLink) obj;
                            Mark.Url url2 = socialPlatformLink.getMark().getMark().getUrl();
                            String value2 = (url2 == null || (httpURI = url2.getHttpURI()) == null) ? str2 : httpURI.getValue();
                            String accessibilityLabel = socialPlatformLink.getAccessibilityLabel();
                            String url3 = socialPlatformLink.getAction().getAffiliatesOutwardLinkAction().getUrl();
                            interfaceC3048aMo12172C.mo12271u(272846382);
                            if (i17 < interfaceC53449i1Arr3.length && ((Boolean) interfaceC53449i1Arr3[i17].getValue()).booleanValue()) {
                                interfaceC3048aMo12172C.mo12271u(764269218);
                                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC53449i1Arr3) | interfaceC3048aMo12172C.mo12283y(i17);
                                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O2 = new Function0() { // from class: jj1.w5
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return C36761e6.m110095O(interfaceC53449i1Arr3, i17);
                                        }
                                    };
                                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                                }
                                interfaceC3048aMo12172C.mo12262r();
                                C36727b8.m109828k(url3, (Function0) objMo12199O2, interfaceC3048aMo12172C, r94);
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            interfaceC3048aMo12172C.mo12271u(272855815);
                            if (value2 == null || value2.length() == 0) {
                                interfaceC74590v = interfaceC74590vM234673a;
                                interfaceC53449i1Arr = interfaceC53449i1Arr3;
                                str = str2;
                                z14 = r94;
                            } else {
                                Modifier.Companion companion3 = Modifier.INSTANCE;
                                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), r94);
                                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, r94);
                                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
                                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion4.m14361e());
                                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                                }
                                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                                C2024l c2024l = C2024l.f10204a;
                                final long jM47433am = C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b);
                                C18518c c18518c = C18518c.f60317a;
                                int i19 = C18518c.f60318b;
                                Modifier modifierM7643d = C2066z0.m7643d(C2043r1.m7587v(companion3, c18518c.m48279V4(interfaceC3048aMo12172C, i19)), C42759h.m134762p(-c18518c.m48517z5(interfaceC3048aMo12172C, i19)), C42759h.m134762p(-c18518c.m48517z5(interfaceC3048aMo12172C, i19)));
                                interfaceC3048aMo12172C.mo12271u(-726190657);
                                boolean zMo12286z = interfaceC3048aMo12172C.mo12286z(jM47433am);
                                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                                if (zMo12286z || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O3 = new Function1() { // from class: jj1.x5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return C36761e6.m110096P(jM47433am, (InterfaceC26244f) obj2);
                                        }
                                    };
                                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                                }
                                interfaceC3048aMo12172C.mo12262r();
                                C1965l.m7193a(modifierM7643d, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0);
                                String str3 = accessibilityLabel == null ? "" : accessibilityLabel;
                                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(value2, false, null, false, 12, null);
                                EnumC62199a enumC62199a = EnumC62199a.f247575l;
                                AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(c18518c.m48239Q4(interfaceC3048aMo12172C, i19), c18518c.m48239Q4(interfaceC3048aMo12172C, i19), null);
                                Modifier modifierM15206a = C3519q2.m15206a(companion3, "socialPlatformLink_" + i17);
                                interfaceC3048aMo12172C.mo12271u(-726172535);
                                boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(i17) | interfaceC3048aMo12172C.mo12203Q(interfaceC53449i1Arr3) | interfaceC3048aMo12172C.mo12203Q(socialPlatformLink) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                                if (zMo12283y || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O4 = new Function0() { // from class: jj1.y5
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return C36761e6.m110097Q(i17, interfaceC53449i1Arr3, socialPlatformLink, interfaceC74590vM234673a);
                                        }
                                    };
                                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                                }
                                interfaceC3048aMo12172C.mo12262r();
                                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                                interfaceC53449i1Arr = interfaceC53449i1Arr3;
                                str = null;
                                interfaceC74590v = interfaceC74590vM234673a;
                                z14 = false;
                                C18399a0.m45666b(remote, modifierM15206a, str3, sizeValue, enumC62199a, null, null, 0, false, (Function0) objMo12199O4, null, null, null, interfaceC3048a2, 24576, 0, 7648);
                                interfaceC3048aMo12172C = interfaceC3048a2;
                                interfaceC3048aMo12172C.mo12244l();
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            r94 = z14;
                            i17 = i18;
                            interfaceC53449i1Arr3 = interfaceC53449i1Arr;
                            str2 = str;
                            interfaceC74590vM234673a = interfaceC74590v;
                        }
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }
            C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.v5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return C36761e6.m110094N(creator, modifier, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                    }
                });
                return;
            }
            return;
        }
        interfaceC3048aMo12172C.mo12256p();
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: jj1.z5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C36761e6.m110098R(creator, modifier, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m110094N(SuccessResponse.Creator creator, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110093M(creator, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m110095O(InterfaceC53449i1[] interfaceC53449i1Arr, int i14) {
        interfaceC53449i1Arr[i14].setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m110096P(long j14, InterfaceC26244f Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        InterfaceC26244f.m77887a1(Canvas, j14, 0.0f, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m110097Q(int i14, InterfaceC53449i1[] interfaceC53449i1Arr, SuccessResponse.SocialPlatformLink socialPlatformLink, InterfaceC74590v interfaceC74590v) {
        if (i14 < interfaceC53449i1Arr.length) {
            interfaceC53449i1Arr[i14].setValue(Boolean.TRUE);
        }
        C75879b.m237783b2(interfaceC74590v, socialPlatformLink.getAction().getAffiliatesOutwardLinkAction(), "Travel Shop");
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m110098R(SuccessResponse.Creator creator, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110093M(creator, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m110099S(final SuccessResponse.ShopDetails shopDetails, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1583797966);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(shopDetails) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1583797966, i15, -1, "com.eg.shareduicomponents.affiliate.TitleAndBio (AffiliatesTravelerShopCurrentPicks.kt:289)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            List<SuccessResponse.CreatorBioBadge> list = null;
            Modifier modifierM7350m = C1998d1.m7350m(companion, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048aMo12172C.mo12271u(-464094134);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: jj1.c6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36761e6.m110100T((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7350m, true, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18400a1.m45685a(C3519q2.m15206a(companion, "creatorShopName"), new EGDSTypographyAttributes(shopDetails.getShopName(), null, true, null, null, 0, 58, null), AbstractC52077e.g.f208213b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.g.f208222k << 6), 0);
            SuccessResponse.PartnerEngagementText partnerEngagementText = shopDetails.getCreator().getPartnerEngagementText();
            List<SuccessResponse.InlineContent1> listM79382a = partnerEngagementText != null ? partnerEngagementText.m79382a() : null;
            interfaceC3048aMo12172C.mo12271u(1355625820);
            if (listM79382a != null) {
                int i16 = 0;
                for (Object obj : listM79382a) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C18465v0.m46468a(((SuccessResponse.InlineContent1) obj).getText(), new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "partnerEngagementText_" + i16), 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 56);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    i16 = i17;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            List<SuccessResponse.CreatorBioBadge> listM79343b = shopDetails.getCreator().m79343b();
            if (listM79343b != null && !listM79343b.isEmpty()) {
                list = listM79343b;
            }
            interfaceC3048aMo12172C.mo12271u(1355639298);
            if (list != null) {
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                Modifier modifierM15206a = C3519q2.m15206a(ScrollKt.m6663b(C1998d1.m7352o(companion3, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i18), 5, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null), "TravelShopBioBadges");
                C2008g c2008g = C2008g.f10113a;
                float fM48112A5 = c18518c.m48112A5(interfaceC3048aMo12172C, i18);
                InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7435p(fM48112A5, companion4.m12808k()), companion4.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion5.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                m110102V(list, interfaceC3048aMo12172C, 0);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.h5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C36761e6.m110101U(shopDetails, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m110100T(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m110101U(SuccessResponse.ShopDetails shopDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110099S(shopDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final void m110102V(@NotNull final List<SuccessResponse.CreatorBioBadge> creatorBioBadges, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsStandardBadge.OnIcon onIcon;
        Icon icon;
        Intrinsics.checkNotNullParameter(creatorBioBadges, "creatorBioBadges");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1711134725);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(creatorBioBadges) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1711134725, i15, -1, "com.eg.shareduicomponents.affiliate.TravelShopBioBadges (AffiliatesTravelerShopCurrentPicks.kt:267)");
            }
            Iterator<T> it = creatorBioBadges.iterator();
            while (it.hasNext()) {
                EgdsStandardBadge egdsStandardBadge = ((SuccessResponse.CreatorBioBadge) it.next()).getAffiliatesBadgeFragment().getBadge().getEgdsStandardBadge();
                EgdsStandardBadge.Graphic graphic = egdsStandardBadge.getGraphic();
                Integer numValueOf = null;
                String token = (graphic == null || (onIcon = graphic.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) ? null : icon.getToken();
                interfaceC3048aMo12172C.mo12271u(575392774);
                if (token != null) {
                    numValueOf = Integer.valueOf(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), token));
                }
                interfaceC3048aMo12172C.mo12262r();
                String text = egdsStandardBadge.getText();
                C18516a c18516a = C18516a.f60310a;
                int i16 = C18516a.f60311b;
                m110104X(text, numValueOf, c18516a.m47250Tl(interfaceC3048aMo12172C, i16), c18516a.m47544f(interfaceC3048aMo12172C, i16), interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.n5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36761e6.m110103W(creatorBioBadges, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: W */
    public static final Unit m110103W(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110102V(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e6 A[ADDED_TO_REGION] */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m110104X(final java.lang.String r37, java.lang.Integer r38, long r39, long r41, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36761e6.m110104X(java.lang.String, java.lang.Integer, long, long, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Y */
    public static final Unit m110105Y(String str, Integer num, long j14, long j15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110104X(str, num, j14, j15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m110106Z(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = "";
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m110108a0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, "");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m110110b0(String str, Integer num, long j14, long j15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110104X(str, num, j14, j15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [boolean, int] */
    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: c0 */
    public static final void m110112c0(@NotNull final AffiliateTravelerShopQuery.AffiliatesTravelerShopDetails data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        ?? r14;
        SuccessResponse successResponse;
        C18518c c18518c;
        int i16;
        Boolean bool;
        Modifier.Companion companion2;
        InterfaceC53449i1 interfaceC53449i1;
        final SuccessResponse successResponse2;
        int i17;
        int i18;
        List<String> listM110114d0;
        SuccessResponse.ShopDetails shopDetails;
        SuccessResponse.Creator creator;
        SuccessResponse.ShopDetails shopDetails2;
        SuccessResponse.Creator creator2;
        List<SuccessResponse.Item> listM79357a;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(384395361);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(384395361, i15, -1, "com.eg.shareduicomponents.affiliate.TravelShopMidSection (AffiliatesTravelerShopCurrentPicks.kt:119)");
            }
            SuccessResponse successResponse3 = data.getSuccessResponse();
            SuccessResponse.CurrentPicks currentPicks = successResponse3 != null ? successResponse3.getCurrentPicks() : null;
            Boolean boolValueOf = (currentPicks == null || (listM79357a = currentPicks.m79357a()) == null) ? null : Boolean.valueOf(listM79357a.isEmpty());
            String creatorHandle = (successResponse3 == null || (shopDetails2 = successResponse3.getShopDetails()) == null || (creator2 = shopDetails2.getCreator()) == null) ? null : creator2.getCreatorHandle();
            InterfaceC61717d interfaceC61717dResolveExperiment = ((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322531j2.getId());
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(1432605950);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1432608208);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1432610429);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new f(interfaceC77835d, interfaceC53449i13, interfaceC53449i12, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion4 = Modifier.INSTANCE;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion5 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion5.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion4);
            InterfaceC3377c.Companion companion6 = InterfaceC3377c.INSTANCE;
            int i19 = i15;
            Function0<InterfaceC3377c> function0M14357a = companion6.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion6.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion6.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion6.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion6.m14362f());
            C2044s c2044s = C2044s.f10280a;
            SuccessResponse successResponse4 = data.getSuccessResponse();
            SuccessResponse.ShopDetails shopDetails3 = successResponse4 != null ? successResponse4.getShopDetails() : null;
            interfaceC3048aMo12172C.mo12271u(1772306308);
            if (shopDetails3 != null) {
                m110099S(shopDetails3, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            SuccessResponse successResponse5 = data.getSuccessResponse();
            SuccessResponse.ExpandableCreatorBio expandableCreatorBio = (successResponse5 == null || (shopDetails = successResponse5.getShopDetails()) == null || (creator = shopDetails.getCreator()) == null) ? null : creator.getExpandableCreatorBio();
            interfaceC3048aMo12172C.mo12271u(1772309672);
            if (expandableCreatorBio == null) {
                companion = companion4;
            } else {
                AffiliatesSpannableExpandoTextFragment affiliatesSpannableExpandoTextFragment = expandableCreatorBio.getAffiliatesSpannableExpandoTextFragment();
                C18518c c18518c2 = C18518c.f60317a;
                int i24 = C18518c.f60318b;
                companion = companion4;
                m110148x(affiliatesSpannableExpandoTextFragment, C3519q2.m15206a(C1998d1.m7352o(companion, c18518c2.m48144E5(interfaceC3048aMo12172C, i24), 0.0f, c18518c2.m48144E5(interfaceC3048aMo12172C, i24), 0.0f, 10, null), "creatorBio"), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c3 = C18518c.f60317a;
            int i25 = C18518c.f60318b;
            Modifier.Companion companion7 = companion;
            C37031n.m110616w(data, C1998d1.m7352o(companion, c18518c3.m48144E5(interfaceC3048aMo12172C, i25), c18518c3.m48128C5(interfaceC3048aMo12172C, i25), c18518c3.m48144E5(interfaceC3048aMo12172C, i25), 0.0f, 8, null), interfaceC3048aMo12172C, i19 & 14, 0);
            interfaceC3048aMo12172C.mo12271u(1772326451);
            if (m110122h0(interfaceC53449i13) && ((listM110114d0 = m110114d0(interfaceC53449i12)) == null || listM110114d0.isEmpty())) {
                r14 = 0;
            } else {
                r14 = 0;
                C2049t1.m7612a(C2043r1.m7574i(companion7, c18518c3.m48144E5(interfaceC3048aMo12172C, i25)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1772331644);
            if (interfaceC61717dResolveExperiment.isControl()) {
                successResponse = successResponse3;
                c18518c = c18518c3;
                i16 = i25;
                bool = boolValueOf;
                companion2 = companion7;
                interfaceC53449i1 = interfaceC53449i13;
            } else {
                Modifier modifierM15206a = C3519q2.m15206a(companion7, "videoExperienceCarousel");
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion5.m12812o(), r14);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, r14);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                Function0<InterfaceC3377c> function0M14357a2 = companion6.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion6.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion6.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion6.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion6.m14362f());
                C2024l c2024l = C2024l.f10204a;
                Modifier modifierM7352o = C1998d1.m7352o(companion7, 0.0f, 0.0f, 0.0f, c18518c3.m48144E5(interfaceC3048aMo12172C, i25), 7, null);
                VideoExperienceCarousalRequestInput videoExperienceCarousalRequestInput = new VideoExperienceCarousalRequestInput(AbstractC46506w0.INSTANCE.m146518b(creatorHandle), null, null, i05.f192663i, "1", null, 38, null);
                Intrinsics.m123812g(creatorHandle);
                interfaceC53449i1 = interfaceC53449i13;
                successResponse = successResponse3;
                i16 = i25;
                companion2 = companion7;
                bool = boolValueOf;
                c18518c = c18518c3;
                C34809z.m103719b(null, videoExperienceCarousalRequestInput, null, null, null, false, null, null, null, modifierM7352o, creatorHandle, m110114d0(interfaceC53449i12), m110122h0(interfaceC53449i13), interfaceC3048aMo12172C, 0, 0, 509);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1772355777);
            Boolean bool2 = Boolean.FALSE;
            if (!Intrinsics.m123810e(bool, bool2) || m110122h0(interfaceC53449i1)) {
                successResponse2 = successResponse;
                i17 = i16;
                i18 = 0;
            } else {
                EgdsHeading egdsHeading = new EgdsHeading(successResponse.getCurrentPicks().getTitle(), um0.f202305l);
                int i26 = i16;
                Modifier modifierM7352o2 = C1998d1.m7352o(C3519q2.m15206a(companion2, "currentPicksTitle"), c18518c.m48144E5(interfaceC3048aMo12172C, i26), 0.0f, 0.0f, 0.0f, 14, null);
                interfaceC3048aMo12172C.mo12271u(1772367347);
                successResponse2 = successResponse;
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(successResponse2);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == companion3.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: jj1.g5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C36761e6.m110116e0(successResponse2, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                i18 = 0;
                i17 = i26;
                C62931l.m195906b(C77028m.m241498f(modifierM7352o2, false, (Function1) objMo12199O4, 1, null), egdsHeading, null, null, 0, interfaceC3048aMo12172C, 0, 28);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (Intrinsics.m123810e(bool, bool2) && !m110122h0(interfaceC53449i1)) {
                m110089I(successResponse2.getCurrentPicks(), interfaceC3048aMo12172C, i18);
                C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48144E5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, i18);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.r5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36761e6.m110118f0(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final List<String> m110114d0(InterfaceC53449i1<List<String>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: e0 */
    public static final Unit m110116e0(SuccessResponse successResponse, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String titleHeadingAccessibilityLabel = successResponse.getCurrentPicks().getTitleHeadingAccessibilityLabel();
        if (titleHeadingAccessibilityLabel == null) {
            titleHeadingAccessibilityLabel = "";
        }
        C77035t.m241632d0(semantics, titleHeadingAccessibilityLabel);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m110118f0(AffiliateTravelerShopQuery.AffiliatesTravelerShopDetails affiliatesTravelerShopDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110112c0(affiliatesTravelerShopDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final void m110120g0(InterfaceC53449i1<List<String>> interfaceC53449i1, List<String> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: h0 */
    public static final boolean m110122h0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: i0 */
    public static final void m110124i0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: p0 */
    public static final void m110138p0(@NotNull Context context, boolean z14) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("affiliates_shared_pref", 0).edit();
        editorEdit.putBoolean("affiliates_survey_pref", z14);
        editorEdit.apply();
    }

    /* renamed from: q0 */
    public static final void m110140q0(int i14, int i15, SuccessResponse.CurrentPicks currentPicks, @NotNull InterfaceC74590v tracking) {
        SuccessResponse.PreviousButton previousButton;
        AffiliatesPagingButton affiliatesPagingButton;
        AffiliatesPagingButton.Action action;
        AffiliatesPagingPrevAction affiliatesPagingPrevAction;
        SuccessResponse.NextButton nextButton;
        AffiliatesPagingButton affiliatesPagingButton2;
        AffiliatesPagingButton.Action action2;
        AffiliatesPagingNextAction affiliatesPagingNextAction;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (i14 > i15) {
            if (currentPicks == null || (nextButton = currentPicks.getNextButton()) == null || (affiliatesPagingButton2 = nextButton.getAffiliatesPagingButton()) == null || (action2 = affiliatesPagingButton2.getAction()) == null || (affiliatesPagingNextAction = action2.getAffiliatesPagingNextAction()) == null) {
                return;
            }
            C75879b.m237769X1(tracking, affiliatesPagingNextAction, "Travel Shop");
            return;
        }
        if (i14 >= i15 || currentPicks == null || (previousButton = currentPicks.getPreviousButton()) == null || (affiliatesPagingButton = previousButton.getAffiliatesPagingButton()) == null || (action = affiliatesPagingButton.getAction()) == null || (affiliatesPagingPrevAction = action.getAffiliatesPagingPrevAction()) == null) {
            return;
        }
        C75879b.m237772Y1(tracking, affiliatesPagingPrevAction, "Travel Shop");
    }

    /* renamed from: r0 */
    public static final void m110142r0(AffiliatesImageCarousalItem affiliatesImageCarousalItem, InterfaceC74590v interfaceC74590v, Context context, String str) {
        AffiliatesImageCarousalItem.CardLinkAction cardLinkAction;
        AffiliatesOutwardLinkAction affiliatesOutwardLinkAction;
        if (affiliatesImageCarousalItem != null && (cardLinkAction = affiliatesImageCarousalItem.getCardLinkAction()) != null && (affiliatesOutwardLinkAction = cardLinkAction.getAffiliatesOutwardLinkAction()) != null) {
            C75879b.m237766W1(interfaceC74590v, affiliatesOutwardLinkAction, "Travel Shop");
        }
        C36733c2.f141118a.m109908a(str, context);
    }

    /* renamed from: x */
    public static final void m110148x(@NotNull final AffiliatesSpannableExpandoTextFragment affiliatesSpannableExpandoTextFragment, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        Intrinsics.checkNotNullParameter(affiliatesSpannableExpandoTextFragment, "affiliatesSpannableExpandoTextFragment");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-997507342);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesSpannableExpandoTextFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-997507342, i15, -1, "com.eg.shareduicomponents.affiliate.BioDescription (AffiliatesTravelerShopCurrentPicks.kt:197)");
            }
            EgdsExpandoPeekFragment egdsExpandoPeekFragment = affiliatesSpannableExpandoTextFragment.getTextControl().getEgdsExpandoPeekFragment();
            AffiliatesSpannableExpandoTextFragment.ExpandedText expandedText = (AffiliatesSpannableExpandoTextFragment.ExpandedText) CollectionsKt.firstOrNull(affiliatesSpannableExpandoTextFragment.m118661c());
            String text = (expandedText == null || (affiliatesSpannableText = expandedText.getAffiliatesSpannableText()) == null || (listM119443b = affiliatesSpannableText.m119443b()) == null || (inlineContent = (AffiliatesSpannableText.InlineContent) CollectionsKt.firstOrNull(listM119443b)) == null || (affiliatesText = inlineContent.getAffiliatesText()) == null) ? null : affiliatesText.getText();
            Integer lines = affiliatesSpannableExpandoTextFragment.getTextControl().getEgdsExpandoPeekFragment().getLines();
            int iIntValue = lines != null ? lines.intValue() : 3;
            AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment = affiliatesSpannableExpandoTextFragment.getExpandAction().getAffiliatesExpandoTextActionFragment();
            final List<AffiliatesExpandoTextActionFragment.Analytic> listM79411a = affiliatesExpandoTextActionFragment != null ? affiliatesExpandoTextActionFragment.m79411a() : null;
            AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment2 = affiliatesSpannableExpandoTextFragment.getCollapseAction().getAffiliatesExpandoTextActionFragment();
            final List<AffiliatesExpandoTextActionFragment.Analytic> listM79411a2 = affiliatesExpandoTextActionFragment2 != null ? affiliatesExpandoTextActionFragment2.m79411a() : null;
            if (text == null || text.length() <= 0) {
                text = null;
            }
            if (text != null) {
                interfaceC3048aMo12172C.mo12271u(1997396822);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1997398678);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                final InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880cM237693a = C75878a.m237693a("Travel Shop", interfaceC3048aMo12172C, 6, 0);
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "AffiliatesExpandoPeek");
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
                ExpandoPeekLink expandoPeekLink = ((Boolean) interfaceC53449i12.getValue()).booleanValue() ? new ExpandoPeekLink(EnumC72105i.f289076g, egdsExpandoPeekFragment.getCollapsedLabel(), egdsExpandoPeekFragment.getExpandedLabel(), null, null, 24, null) : null;
                interfaceC3048aMo12172C.mo12271u(-681817081);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(listM79411a) | interfaceC3048aMo12172C.mo12203Q(interfaceC75880cM237693a) | interfaceC3048aMo12172C.mo12203Q(listM79411a2);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: jj1.a6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C36761e6.m110149y(interfaceC53449i1, listM79411a, listM79411a2, interfaceC75880cM237693a, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18462u.m46435b(zBooleanValue, (Function1) objMo12199O3, expandoPeekLink, false, C76975c.m241308e(1766411172, true, new a(text, iIntValue, interfaceC53449i12), interfaceC3048aMo12172C, 54), C76975c.m241308e(-1327414781, true, new b(text), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (ExpandoPeekLink.f227343f << 6) | 221184, 8);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.b6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36761e6.m110150z(affiliatesSpannableExpandoTextFragment, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m110149y(InterfaceC53449i1 interfaceC53449i1, List list, List list2, InterfaceC75880c interfaceC75880c, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        if (z14) {
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesExpandoTextActionFragment.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                    AffiliatesAnalyticEvent affiliatesAnalyticEventM180933j = affiliatesInteractionAnalyticEvent != null ? C57833a.m180933j(affiliatesInteractionAnalyticEvent) : null;
                    if (affiliatesAnalyticEventM180933j != null) {
                        arrayList.add(affiliatesAnalyticEventM180933j);
                    }
                }
                interfaceC75880c.mo237696a(arrayList);
            }
        } else if (list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2 = ((AffiliatesExpandoTextActionFragment.Analytic) it4.next()).getAffiliatesInteractionAnalyticEvent();
                AffiliatesAnalyticEvent affiliatesAnalyticEventM180933j2 = affiliatesInteractionAnalyticEvent2 != null ? C57833a.m180933j(affiliatesInteractionAnalyticEvent2) : null;
                if (affiliatesAnalyticEventM180933j2 != null) {
                    arrayList2.add(affiliatesAnalyticEventM180933j2);
                }
            }
            interfaceC75880c.mo237696a(arrayList2);
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m110150z(AffiliatesSpannableExpandoTextFragment affiliatesSpannableExpandoTextFragment, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110148x(affiliatesSpannableExpandoTextFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
