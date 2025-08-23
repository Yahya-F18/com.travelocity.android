package lj1;

import ak1.InterfaceC1248d;
import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ck1.AffiliatesAddRemoveInputData;
import ck1.C8322b;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import defpackage.C35843j;
import du3.C23268a;
import fk1.C27381a0;
import fk1.C27384c;
import fk1.C27393g0;
import fk1.C27414r;
import ge.EgdsHeading;
import ge.EgdsImageCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lj1.C44067m;
import ma.AbstractC46506w0;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import ok1.C57833a;
import p378kc.AffiliateButton;
import p378kc.AffiliatesAddOrRemoveCollectionItemAction;
import p378kc.AffiliatesAnalyticEvent;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesFormError;
import p378kc.AffiliatesIconSwitch;
import p378kc.AffiliatesInitiateAddOrRemoveItemByCollectionsResponse;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesMessagingCard;
import p378kc.AffiliatesNavigateAction;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesToggleCard;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pj1.C60328f;
import pj1.CollectionCards;
import qc3.AbstractC62205g;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62203e;
import qq1.C62931l;
import re.UiGraphicFragment;
import uk1.C75878a;
import uk1.InterfaceC75880c;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: AffiliateAddorRemoveItemByCollectionScreen.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001as\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u000628\u0010\f\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\u000e0\bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aj\u0010\u001b\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112K\u0010\u001a\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u000e0\u0014H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001aL\u0010 \u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00162\b\b\u0002\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000e0\u001fH\u0003¢\u0006\u0004\b \u0010!\u001a!\u0010$\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b$\u0010%¨\u0006'²\u0006\u000e\u0010&\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lkc/vg;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "isMutationLoading", "Lkc/bd;", "affiliatesFormError", "Lkotlin/Function2;", "Lkc/d3;", "Lkotlin/ParameterName;", "name", "action", "", "", "i", "(Lkc/vg;Landroidx/compose/ui/Modifier;ZLkc/bd;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", "Lpj1/g;", "card", "Lkotlin/Function3;", "selected", "Lkc/dt;", "item", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "itemClicked", "t", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "roundedIcon", "checkStatus", "Lkotlin/Function1;", "l", "(Lkc/dt;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lge/o4;", "cardData", "q", "(Lge/o4;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "isSelected", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lj1.m */
/* loaded from: classes18.dex */
public final class C44067m {

    /* compiled from: AffiliateAddorRemoveItemByCollectionScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.addRemoveItemfromCollection.ui.ui.addToCollection.AffiliateAddorRemoveItemByCollectionScreenKt$AffiliateAddorRemoveCollectionItemScreen$2$1", m123675f = "AffiliateAddorRemoveItemByCollectionScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: lj1.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f176751d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f176752e;

        /* renamed from: f */
        public final /* synthetic */ boolean f176753f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f176754g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14, InterfaceC53426d3<Boolean> interfaceC53426d3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f176752e = interfaceC53449i1;
            this.f176753f = z14;
            this.f176754g = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f176752e, this.f176753f, this.f176754g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f176751d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f176752e.setValue(Boxing.m123669a(!this.f176753f && this.f176754g.getValue().booleanValue()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliateAddorRemoveItemByCollectionScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lj1.m$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f176755d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesInitiateAddOrRemoveItemByCollectionsResponse f176756e;

        /* renamed from: f */
        public final /* synthetic */ Function2<AffiliatesButtonAction, Object, Unit> f176757f;

        /* renamed from: g */
        public final /* synthetic */ C60328f f176758g;

        /* renamed from: h */
        public final /* synthetic */ AffiliatesFormError f176759h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f176760i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC1248d<String> f176761j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, AffiliatesInitiateAddOrRemoveItemByCollectionsResponse affiliatesInitiateAddOrRemoveItemByCollectionsResponse, Function2<? super AffiliatesButtonAction, Object, Unit> function2, C60328f c60328f, AffiliatesFormError affiliatesFormError, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC1248d<String> interfaceC1248d) {
            this.f176755d = modifier;
            this.f176756e = affiliatesInitiateAddOrRemoveItemByCollectionsResponse;
            this.f176757f = function2;
            this.f176758g = c60328f;
            this.f176759h = affiliatesFormError;
            this.f176760i = interfaceC53449i1;
            this.f176761j = interfaceC1248d;
        }

        /* renamed from: m */
        public static final Unit m138520m(Function2 function2, AffiliatesInitiateAddOrRemoveItemByCollectionsResponse affiliatesInitiateAddOrRemoveItemByCollectionsResponse, AffiliatesButtonAction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function2.invoke(it, affiliatesInitiateAddOrRemoveItemByCollectionsResponse.getCreateCollectionForm().getCreateCollectionForm());
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m138521n(AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.AdditionalOption additionalOption, InterfaceC75880c interfaceC75880c, Function2 function2, InterfaceC1248d interfaceC1248d) {
            ArrayList arrayList = new ArrayList();
            AffiliatesNavigateAction affiliatesNavigateAction = additionalOption.getAffiliatesMessagingCard().getAction().getAffiliatesNavigateAction();
            if (affiliatesNavigateAction != null) {
                List<AffiliatesNavigateAction.Analytic> listM117574a = affiliatesNavigateAction.m117574a();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM117574a, 10));
                Iterator<T> it = listM117574a.iterator();
                while (true) {
                    Boolean boolValueOf = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesNavigateAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                    if (affiliatesInteractionAnalyticEvent != null) {
                        boolValueOf = Boolean.valueOf(arrayList.add(C57833a.m180933j(affiliatesInteractionAnalyticEvent)));
                    }
                    arrayList2.add(boolValueOf);
                }
                interfaceC75880c.mo237696a(arrayList);
                function2.invoke(C8322b.m34130a(), null);
                interfaceC1248d.mo3800a(affiliatesNavigateAction.getDestination());
            }
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m138522r(Function2 function2, C60328f c60328f, AffiliatesButtonAction it) {
            String itemName;
            String itemDescription;
            Intrinsics.checkNotNullParameter(it, "it");
            AffiliatesAddOrRemoveCollectionItemAction affiliatesAddOrRemoveCollectionItemAction = it.getAffiliatesAddOrRemoveCollectionItemAction();
            String str = "";
            if (affiliatesAddOrRemoveCollectionItemAction == null || (itemName = affiliatesAddOrRemoveCollectionItemAction.getItemName()) == null) {
                itemName = "";
            }
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            if (affiliatesAddOrRemoveCollectionItemAction != null && (itemDescription = affiliatesAddOrRemoveCollectionItemAction.getItemDescription()) != null) {
                str = itemDescription;
            }
            function2.invoke(it, new AffiliatesAddRemoveInputData(itemName, companion.m146518b(str), c60328f.m188258p3().m34126a(), c60328f.m188258p3().m34127b()));
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m138523v(C60328f c60328f, boolean z14, AffiliatesToggleCard item, int i14) {
            Intrinsics.checkNotNullParameter(item, "item");
            c60328f.m188262t3(z14, item, i14);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws NoSuchFieldException, Resources.NotFoundException {
            m138524k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m138524k(InterfaceC3048a interfaceC3048a, int i14) throws NoSuchFieldException, Resources.NotFoundException {
            AffiliatesFormError.ErrorMessage errorMessage;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-136027188, i14, -1, "com.eg.shareduicomponents.affiliate.addRemoveItemfromCollection.ui.ui.addToCollection.AffiliateAddorRemoveCollectionItemScreen.<anonymous>.<anonymous> (AffiliateAddorRemoveItemByCollectionScreen.kt:103)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(this.f176755d, 0.0f, 1, null);
            final AffiliatesInitiateAddOrRemoveItemByCollectionsResponse affiliatesInitiateAddOrRemoveItemByCollectionsResponse = this.f176756e;
            final Function2<AffiliatesButtonAction, Object, Unit> function2 = this.f176757f;
            final C60328f c60328f = this.f176758g;
            AffiliatesFormError affiliatesFormError = this.f176759h;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f176760i;
            final InterfaceC1248d<String> interfaceC1248d = this.f176761j;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AffiliateButton affiliateButton = affiliatesInitiateAddOrRemoveItemByCollectionsResponse.getDismissButton().getAffiliateButton();
            List listM123518e = C41062e.m123518e(affiliatesInitiateAddOrRemoveItemByCollectionsResponse.getCreateCollectionButton().getAffiliateButton());
            interfaceC3048a.mo12271u(854977140);
            boolean zMo12268t = interfaceC3048a.mo12268t(function2) | interfaceC3048a.mo12203Q(affiliatesInitiateAddOrRemoveItemByCollectionsResponse);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lj1.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44067m.b.m138520m(function2, affiliatesInitiateAddOrRemoveItemByCollectionsResponse, (AffiliatesButtonAction) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C27381a0.m81567c(affiliateButton, listM123518e, (Function1) objMo12199O, interfaceC3048a, 0, 0);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7546b = InterfaceC2039q.m7546b(c2044s, C1998d1.m7350m(companion3, c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 2, null), 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7546b);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            Modifier modifierM7352o = C1998d1.m7352o(companion3, 0.0f, c18518c.m48215N4(interfaceC3048a, i15), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a3 = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion2.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C62931l.m195906b(null, new EgdsHeading(affiliatesInitiateAddOrRemoveItemByCollectionsResponse.getTitle(), um0.f202304k), null, null, 0, interfaceC3048a, 0, 29);
            interfaceC3048a.mo12244l();
            List<CollectionCards> listM188259q3 = c60328f.m188259q3();
            interfaceC3048a.mo12271u(-833837840);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c60328f);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function3() { // from class: lj1.o
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C44067m.b.m138523v(c60328f, ((Boolean) obj).booleanValue(), (AffiliatesToggleCard) obj2, ((Integer) obj3).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C44067m.m138509t(listM188259q3, (Function3) objMo12199O2, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7352o(companion3, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 8, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a, 0);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a4 = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a4);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a3, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion2.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion2.m14362f());
            List<AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.AdditionalOption> listM119637a = affiliatesInitiateAddOrRemoveItemByCollectionsResponse.m119637a();
            if (listM119637a.isEmpty()) {
                listM119637a = null;
            }
            interfaceC3048a.mo12271u(-833818673);
            if (listM119637a != null) {
                for (final AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.AdditionalOption additionalOption : listM119637a) {
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    Modifier modifierM7573h2 = C2043r1.m7573h(companion4, 0.0f, 1, null);
                    C18518c c18518c2 = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    Modifier modifierM7352o2 = C1998d1.m7352o(modifierM7573h2, 0.0f, 0.0f, 0.0f, c18518c2.m48144E5(interfaceC3048a, i16), 7, null);
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
                    int iM167445a5 = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a, modifierM7352o2);
                    InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a5 = companion5.m14357a();
                    if (interfaceC3048a.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a.mo12250n();
                    if (interfaceC3048a.getInserting()) {
                        interfaceC3048a.mo12213V(function0M14357a5);
                    } else {
                        interfaceC3048a.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048a);
                    C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7537b, companion5.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion5.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion5.m14358b();
                    if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                        interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                        interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion5.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    final InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880cM237693a = C75878a.m237693a(null, interfaceC3048a, 0, 1);
                    AffiliatesMessagingCard affiliatesMessagingCard = additionalOption.getAffiliatesMessagingCard();
                    Modifier modifierM7352o3 = C1998d1.m7352o(companion4, c18518c2.m48120B5(interfaceC3048a, i16), 0.0f, c18518c2.m48120B5(interfaceC3048a, i16), 0.0f, 10, null);
                    AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null);
                    AbstractC52073a.c cVar2 = new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null);
                    interfaceC3048a.mo12271u(-1028150427);
                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(additionalOption) | interfaceC3048a.mo12203Q(interfaceC75880cM237693a) | interfaceC3048a.mo12268t(function2) | interfaceC3048a.mo12203Q(interfaceC1248d);
                    Object objMo12199O3 = interfaceC3048a.mo12199O();
                    if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: lj1.p
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C44067m.b.m138521n(additionalOption, interfaceC75880cM237693a, function2, interfaceC1248d);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a.mo12262r();
                    int i17 = AbstractC52073a.c.f208127f;
                    C27393g0.m81582c(affiliatesMessagingCard, modifierM7352o3, cVar, cVar2, (Function0) objMo12199O3, interfaceC3048a, (i17 << 6) | (i17 << 9), 0);
                    interfaceC3048a.mo12244l();
                }
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            AffiliatesSpannableText affiliatesSpannableText = (affiliatesFormError == null || (errorMessage = affiliatesFormError.getErrorMessage()) == null) ? null : errorMessage.getAffiliatesSpannableText();
            interfaceC3048a.mo12271u(-833749583);
            if (affiliatesSpannableText != null) {
                Modifier.Companion companion6 = Modifier.INSTANCE;
                C18518c c18518c3 = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                C27414r.m81641b(affiliatesSpannableText, C1998d1.m7352o(companion6, c18518c3.m48128C5(interfaceC3048a, i18), c18518c3.m48120B5(interfaceC3048a, i18), c18518c3.m48128C5(interfaceC3048a, i18), 0.0f, 8, null), interfaceC3048a, 0, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7573h3 = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c4 = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifierM7573h3, c18518c4.m48112A5(interfaceC3048a, i19), c18518c4.m48112A5(interfaceC3048a, i19), c18518c4.m48112A5(interfaceC3048a, i19), c18518c4.m48485v5(interfaceC3048a, i19));
            EnumC82438h enumC82438h = EnumC82438h.f340254h;
            AffiliateButton affiliateButton2 = affiliatesInitiateAddOrRemoveItemByCollectionsResponse.getSaveButton().getAffiliateButton();
            boolean zBooleanValue = interfaceC53449i1.getValue().booleanValue();
            interfaceC3048a.mo12271u(-833715306);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(function2) | interfaceC3048a.mo12203Q(c60328f);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: lj1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44067m.b.m138522r(function2, c60328f, (AffiliatesButtonAction) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C35843j.m107161e(modifierM7351n, affiliateButton2, enumC82438h, zBooleanValue, null, (Function1) objMo12199O4, interfaceC3048a, 384, 16);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"lj1/m$c", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lj1.m$c */
    public static final class c implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ C60328f f176762a;

        public c(C60328f c60328f) {
            this.f176762a = c60328f;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f176762a.m188257o3();
        }
    }

    /* compiled from: AffiliateAddorRemoveItemByCollectionScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lj1.m$d */
    public static final class d implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesToggleCard f176763d;

        /* renamed from: e */
        public final /* synthetic */ boolean f176764e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f176765f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f176766g;

        /* JADX WARN: Multi-variable type inference failed */
        public d(AffiliatesToggleCard affiliatesToggleCard, boolean z14, Function1<? super Boolean, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f176763d = affiliatesToggleCard;
            this.f176764e = z14;
            this.f176765f = function1;
            this.f176766g = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m138526h(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
            C44067m.m138503n(interfaceC53449i1, !C44067m.m138502m(interfaceC53449i1));
            function1.invoke(Boolean.valueOf(C44067m.m138502m(interfaceC53449i1)));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m138527g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            String strM120541e;
            Image image;
            Image image2;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1350166776, i14, -1, "com.eg.shareduicomponents.affiliate.addRemoveItemfromCollection.ui.ui.addToCollection.CollectionItem.<anonymous> (AffiliateAddorRemoveItemByCollectionScreen.kt:264)");
            }
            EgdsImageCard egdsImageCard = this.f176763d.getCard().getEgdsImageCard();
            EgdsImageCard.Image image3 = egdsImageCard.getImage();
            String strM120543g = (image3 == null || (image2 = image3.getImage()) == null) ? null : image2.m120543g();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7573h(companion, 0.0f, 1, null), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            boolean z14 = this.f176764e;
            AffiliatesToggleCard affiliatesToggleCard = this.f176763d;
            final Function1<Boolean, Unit> function1 = this.f176765f;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f176766g;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            EgdsImageCard.Image image4 = egdsImageCard.getImage();
            if (image4 == null || (image = image4.getImage()) == null || (strM120541e = image.m120541e()) == null) {
                strM120541e = "";
            }
            float f14 = 52;
            C18399a0.m45666b(C57833a.m180924a(strM120543g), companion, strM120541e, new AbstractC62205g.SizeValue(C42759h.m134762p(f14), C42759h.m134762p(f14), null), EnumC62199a.f247572i, new EGDSImageRoundCorner(z14 ? EnumC62203e.f247606g : EnumC62203e.f247605f, null, 2, null), null, 0, false, null, null, null, null, interfaceC3048a, 24624, 0, 8128);
            C44067m.m138506q(egdsImageCard, InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048a, 0, 0);
            AffiliatesIconSwitch affiliatesIconSwitch = affiliatesToggleCard.getSwitch().getAffiliatesIconSwitch();
            UiGraphicFragment uiGraphicFragment = C44067m.m138502m(interfaceC53449i1) ? affiliatesIconSwitch.getOnIcon().getUiGraphicFragment() : affiliatesIconSwitch.getOffIcon().getUiGraphicFragment();
            interfaceC3048a.mo12271u(1588908658);
            boolean zMo12268t = interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: lj1.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C44067m.d.m138526h(function1, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C27384c.m81572c(uiGraphicFragment, (Function0) objMo12199O, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m138527g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateAddorRemoveItemByCollectionScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lj1.m$e */
    public static final class e implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<CollectionCards> f176767d;

        /* renamed from: e */
        public final /* synthetic */ Function3<Boolean, AffiliatesToggleCard, Integer, Unit> f176768e;

        /* JADX WARN: Multi-variable type inference failed */
        public e(List<CollectionCards> list, Function3<? super Boolean, ? super AffiliatesToggleCard, ? super Integer, Unit> function3) {
            this.f176767d = list;
            this.f176768e = function3;
        }

        /* renamed from: h */
        public static final Unit m138529h(Function3 function3, AffiliatesToggleCard affiliatesToggleCard, int i14, boolean z14) {
            function3.invoke(Boolean.valueOf(z14), affiliatesToggleCard, Integer.valueOf(i14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m138530g(InterfaceC2082c items, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1995260326, i15, -1, "com.eg.shareduicomponents.affiliate.addRemoveItemfromCollection.ui.ui.addToCollection.CollectionList.<anonymous>.<anonymous>.<anonymous> (AffiliateAddorRemoveItemByCollectionScreen.kt:233)");
            }
            final AffiliatesToggleCard collectionCard = this.f176767d.get(i14).getCollectionCard();
            boolean currentCheckStatus = this.f176767d.get(i14).getCurrentCheckStatus();
            interfaceC3048a.mo12271u(-371400004);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f176768e) | interfaceC3048a.mo12203Q(collectionCard) | ((i15 & 112) == 32);
            final Function3<Boolean, AffiliatesToggleCard, Integer, Unit> function3 = this.f176768e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lj1.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44067m.e.m138529h(function3, collectionCard, i14, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C44067m.m138501l(collectionCard, false, currentCheckStatus, (Function1) objMo12199O, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m138530g(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m138498i(final p378kc.AffiliatesInitiateAddOrRemoveItemByCollectionsResponse r21, androidx.compose.p019ui.Modifier r22, boolean r23, p378kc.AffiliatesFormError r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super p378kc.AffiliatesButtonAction, java.lang.Object, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lj1.C44067m.m138498i(kc.vg, androidx.compose.ui.Modifier, boolean, kc.bd, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final InterfaceC53418c0 m138499j(C60328f c60328f, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new c(c60328f);
    }

    /* renamed from: k */
    public static final Unit m138500k(AffiliatesInitiateAddOrRemoveItemByCollectionsResponse affiliatesInitiateAddOrRemoveItemByCollectionsResponse, Modifier modifier, boolean z14, AffiliatesFormError affiliatesFormError, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m138498i(affiliatesInitiateAddOrRemoveItemByCollectionsResponse, modifier, z14, affiliatesFormError, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m138501l(final p378kc.AffiliatesToggleCard r21, boolean r22, final boolean r23, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lj1.C44067m.m138501l(kc.dt, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final boolean m138502m(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: n */
    public static final void m138503n(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: o */
    public static final Unit m138504o(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
        m138503n(interfaceC53449i1, !m138502m(interfaceC53449i1));
        function1.invoke(Boolean.valueOf(m138502m(interfaceC53449i1)));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m138505p(AffiliatesToggleCard affiliatesToggleCard, boolean z14, boolean z15, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m138501l(affiliatesToggleCard, z14, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m138506q(final ge.EgdsImageCard r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lj1.C44067m.m138506q(ge.o4, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m138507r(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m138508s(EgdsImageCard egdsImageCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m138506q(egdsImageCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m138509t(final List<CollectionCards> list, final Function3<? super Boolean, ? super AffiliatesToggleCard, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-250391159);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-250391159, i15, -1, "com.eg.shareduicomponents.affiliate.addRemoveItemfromCollection.ui.ui.addToCollection.CollectionList (AffiliateAddorRemoveItemByCollectionScreen.kt:227)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(-1111250676);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(list);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lj1.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44067m.m138510u(list, function3, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifierM7352o, null, null, false, fVarM7434o, null, null, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 238);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lj1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44067m.m138511v(list, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m138510u(List list, Function3 function3, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8446e(LazyColumn, list.size(), null, null, C76975c.m241306c(1995260326, true, new e(list, function3)), 6, null);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m138511v(List list, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m138509t(list, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
