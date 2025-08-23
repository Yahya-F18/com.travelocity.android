package v92;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18432h;
import du3.C23268a;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l92.C43319j;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechBanner;
import p390ku.InsurtechUiBanner;
import p390ku.UpfunnelInsurtechLink;
import qr1.C62963h;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wb3.AbstractC79138a;
import wb3.AbstractC79142e;
import wb3.EGDSBannerLink;
import wb3.EnumC79139b;
import wb3.EnumC79141d;
import xv3.InterfaceC84103o0;

/* compiled from: InsurtechUIBanner.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lku/u;", "insurtechBanner", "Lkotlin/Function0;", "", "onErrorLinkClick", "b", "(Landroidx/compose/ui/Modifier;Lku/u;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "theme", "Lwb3/d;", "d", "(Ljava/lang/String;)Lwb3/d;", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v92.b */
/* loaded from: classes19.dex */
public final class C77493b {

    /* compiled from: InsurtechUIBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.internal.insurtechBanner.InsurtechUIBannerKt$InsurtechUIBanner$1$1", m123675f = "InsurtechUIBanner.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: v92.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f315203d;

        /* renamed from: e */
        public final /* synthetic */ InsurtechBanner f315204e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f315205f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InsurtechBanner insurtechBanner, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f315204e = insurtechBanner;
            this.f315205f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f315204e, this.f315205f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ClientSideAnalytics clientSideAnalytics;
            C23268a.m68194g();
            if (this.f315203d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InsurtechBanner.DisplayAnalytics displayAnalytics = this.f315204e.getDisplayAnalytics();
            if (displayAnalytics != null && (clientSideAnalytics = displayAnalytics.getClientSideAnalytics()) != null) {
                C43319j.m136619c(clientSideAnalytics, this.f315205f, null, 2, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: b */
    public static final void m243043b(Modifier modifier, @NotNull final InsurtechBanner insurtechBanner, @NotNull final Function0<Unit> onErrorLinkClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InsurtechBanner.Action action;
        UpfunnelInsurtechLink upfunnelInsurtechLink;
        Icon icon;
        Intrinsics.checkNotNullParameter(insurtechBanner, "insurtechBanner");
        Intrinsics.checkNotNullParameter(onErrorLinkClick, "onErrorLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1749587037);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(insurtechBanner) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onErrorLinkClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1749587037, i16, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechBanner.InsurtechUIBanner (InsurtechUIBanner.kt:36)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1942740151);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(insurtechBanner) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            AbstractC79138a.Link link = null;
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(insurtechBanner, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            InsurtechUiBanner insurtechUiBanner = insurtechBanner.getBanner().getInsurtechUiBanner();
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "InsurtechUIBanner");
            AbstractC79142e bVar = Intrinsics.m123810e(insurtechUiBanner.getFullWidth(), Boolean.TRUE) ? AbstractC79142e.a.f325978b : new AbstractC79142e.b(EnumC79139b.f325966e);
            String heading = insurtechUiBanner.getHeading();
            String message = insurtechUiBanner.getMessage();
            if (message.length() == 0) {
                message = null;
            }
            InsurtechUiBanner.Icon icon2 = insurtechUiBanner.getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(1942758549);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            EnumC79141d enumC79141dM243045d = m243045d(insurtechUiBanner.getTheme());
            List<InsurtechBanner.Action> listM132658a = insurtechBanner.m132658a();
            if (listM132658a != null && (action = (InsurtechBanner.Action) CollectionsKt.firstOrNull(listM132658a)) != null && (upfunnelInsurtechLink = action.getUpfunnelInsurtechLink()) != null) {
                link = new AbstractC79138a.Link(new EGDSBannerLink(upfunnelInsurtechLink.getText(), onErrorLinkClick));
            }
            C18432h.m45947j(modifierM15206a, bVar, heading, message, numM195972m, link, enumC79141dM243045d, interfaceC3048aMo12172C, AbstractC79142e.f325977a << 3, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v92.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77493b.m243044c(modifier3, insurtechBanner, onErrorLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m243044c(Modifier modifier, InsurtechBanner insurtechBanner, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m243043b(modifier, insurtechBanner, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final EnumC79141d m243045d(String str) {
        return Intrinsics.m123810e(str, "error") ? EnumC79141d.f325973f : Intrinsics.m123810e(str, "critical") ? EnumC79141d.f325972e : EnumC79141d.f325972e;
    }
}
