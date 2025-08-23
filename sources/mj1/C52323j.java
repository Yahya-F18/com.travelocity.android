package mj1;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import fk1.C27417s0;
import fk1.C27426x;
import kotlin.C36771f4;
import kotlin.C36825ja;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lj1.C44077w;
import lk1.C44156b;
import lk1.InterfaceC44157c;
import ma.AbstractC46506w0;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesInitiateAddOrRemoveCollectionItemRequestInput;
import md0.AffiliatesInitiateCollectionItemRequestInput;
import md0.AffiliatesPropertyContextInput;
import mj1.C52323j;
import nj1.C55268q;
import oj1.C57807a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesFormError;
import p378kc.AffiliatesToast;
import p396l2.C42759h;
import p658v0.C76975c;
import p662v4.C77246a;
import pj1.C60326d;
import rz2.C66903q;
import sb3.EnumC68193r;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74591w;
import vj1.C77854s;
import xv3.InterfaceC84103o0;
import zj1.AbstractC87885a;

/* compiled from: AddToCollectionEntry.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0007\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aG\u0010\u0017\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0088\u0001\u0010*\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010\u001f2)\u0010\n\u001a%\u0012\u0004\u0012\u00020\t\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050'H\u0007¢\u0006\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Law3/s0;", "", "hotelId", "Lkotlin/Function1;", "Lkc/zs;", "", "onDismiss", "j", "(Law3/s0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkc/d3;", "action", "", "data", "Llk1/c;", "toolboxSurveySurveySource", "Ljj1/ja;", "toolbarDuetSurveyViewModel", "Landroid/content/Context;", "localContext", "Ltz2/o;", "experimentProvider", "Lpj1/d;", "viewModel", "s", "(Lkc/d3;Ljava/lang/Object;Llk1/c;Ljj1/ja;Landroid/content/Context;Ltz2/o;Lpj1/d;)V", "Lzj1/a;", "affiliateViews", "Lmd0/s7;", "affiliatesContext", "Lmd0/ze;", "propertyContextInput", "Lkc/bd;", "createCollectionFailureResponse", "addOrRemoveItemMutationFailureResponse", "", "collectionFormMutationLoading", "addOrRemoveItemMutationLoading", "propertyDescriptionItemValidationLoading", "propertyDescriptionItemValidationError", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "q", "(Lzj1/a;Lmd0/s7;Lmd0/ze;Lkc/bd;Lkc/bd;ZZZLkc/bd;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mj1.j */
/* loaded from: classes18.dex */
public final class C52323j {

    /* compiled from: AddToCollectionEntry.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.addRemoveItemfromCollection.ui.ui.addToCollectionEntry.AddToCollectionEntryKt$AddToCollectionEntry$1$1", m123675f = "AddToCollectionEntry.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mj1.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f209512d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f209513e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AffiliatesToast, Unit> f209514f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<AffiliatesToast> f209515g;

        /* renamed from: h */
        public final /* synthetic */ C60326d f209516h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<Boolean> interfaceC53426d3, Function1<? super AffiliatesToast, Unit> function1, InterfaceC53426d3<AffiliatesToast> interfaceC53426d32, C60326d c60326d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f209513e = interfaceC53426d3;
            this.f209514f = function1;
            this.f209515g = interfaceC53426d32;
            this.f209516h = c60326d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f209513e, this.f209514f, this.f209515g, this.f209516h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f209512d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (!this.f209513e.getValue().booleanValue()) {
                this.f209514f.invoke(this.f209515g.getValue());
                this.f209516h.m188246L3();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AddToCollectionEntry.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mj1.j$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC87885a> f209517d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesPropertyContextInput f209518e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AffiliatesFormError> f209519f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<AffiliatesFormError> f209520g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f209521h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f209522i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f209523j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<AffiliatesFormError> f209524k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC44157c f209525l;

        /* renamed from: m */
        public final /* synthetic */ C36825ja f209526m;

        /* renamed from: n */
        public final /* synthetic */ Context f209527n;

        /* renamed from: o */
        public final /* synthetic */ AbstractC74583o f209528o;

        /* renamed from: p */
        public final /* synthetic */ C60326d f209529p;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC87885a> interfaceC53426d3, AffiliatesPropertyContextInput affiliatesPropertyContextInput, InterfaceC53426d3<AffiliatesFormError> interfaceC53426d32, InterfaceC53426d3<AffiliatesFormError> interfaceC53426d33, InterfaceC53426d3<Boolean> interfaceC53426d34, InterfaceC53426d3<Boolean> interfaceC53426d35, InterfaceC53426d3<Boolean> interfaceC53426d36, InterfaceC53426d3<AffiliatesFormError> interfaceC53426d37, InterfaceC44157c interfaceC44157c, C36825ja c36825ja, Context context, AbstractC74583o abstractC74583o, C60326d c60326d) {
            this.f209517d = interfaceC53426d3;
            this.f209518e = affiliatesPropertyContextInput;
            this.f209519f = interfaceC53426d32;
            this.f209520g = interfaceC53426d33;
            this.f209521h = interfaceC53426d34;
            this.f209522i = interfaceC53426d35;
            this.f209523j = interfaceC53426d36;
            this.f209524k = interfaceC53426d37;
            this.f209525l = interfaceC44157c;
            this.f209526m = c36825ja;
            this.f209527n = context;
            this.f209528o = abstractC74583o;
            this.f209529p = c60326d;
        }

        /* renamed from: h */
        public static final Unit m164565h(InterfaceC44157c interfaceC44157c, C36825ja c36825ja, Context context, AbstractC74583o abstractC74583o, C60326d c60326d, AffiliatesButtonAction action, Object obj) {
            Intrinsics.checkNotNullParameter(action, "action");
            C52323j.m164561s(action, obj, interfaceC44157c, c36825ja, context, abstractC74583o, c60326d);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m164566g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1453065011, i14, -1, "com.eg.shareduicomponents.affiliate.addRemoveItemfromCollection.ui.ui.addToCollectionEntry.AddToCollectionEntry.<anonymous> (AddToCollectionEntry.kt:109)");
            }
            Modifier modifierM7574i = C2043r1.m7574i(Modifier.INSTANCE, C42759h.m134762p(C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp) - C18518c.f60317a.m48509y5(interfaceC3048a, C18518c.f60318b)));
            InterfaceC53426d3<AbstractC87885a> interfaceC53426d3 = this.f209517d;
            AffiliatesPropertyContextInput affiliatesPropertyContextInput = this.f209518e;
            InterfaceC53426d3<AffiliatesFormError> interfaceC53426d32 = this.f209519f;
            InterfaceC53426d3<AffiliatesFormError> interfaceC53426d33 = this.f209520g;
            InterfaceC53426d3<Boolean> interfaceC53426d34 = this.f209521h;
            InterfaceC53426d3<Boolean> interfaceC53426d35 = this.f209522i;
            InterfaceC53426d3<Boolean> interfaceC53426d36 = this.f209523j;
            InterfaceC53426d3<AffiliatesFormError> interfaceC53426d37 = this.f209524k;
            final InterfaceC44157c interfaceC44157c = this.f209525l;
            final C36825ja c36825ja = this.f209526m;
            final Context context = this.f209527n;
            final AbstractC74583o abstractC74583o = this.f209528o;
            final C60326d c60326d = this.f209529p;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7574i);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AbstractC87885a value = interfaceC53426d3.getValue();
            AffiliatesClientContextInput affiliatesClientContextInputM110173d = C36771f4.f141304a.m110173d();
            AffiliatesFormError value2 = interfaceC53426d32.getValue();
            AffiliatesFormError value3 = interfaceC53426d33.getValue();
            boolean zBooleanValue = interfaceC53426d34.getValue().booleanValue();
            boolean zBooleanValue2 = interfaceC53426d35.getValue().booleanValue();
            boolean zBooleanValue3 = interfaceC53426d36.getValue().booleanValue();
            AffiliatesFormError value4 = interfaceC53426d37.getValue();
            interfaceC3048a.mo12271u(-2024075623);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC44157c) | interfaceC3048a.mo12268t(c36825ja) | interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(abstractC74583o) | interfaceC3048a.mo12203Q(c60326d);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function2() { // from class: mj1.k
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C52323j.b.m164565h(interfaceC44157c, c36825ja, context, abstractC74583o, c60326d, (AffiliatesButtonAction) obj, obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C52323j.m164559q(value, affiliatesClientContextInputM110173d, affiliatesPropertyContextInput, value2, value3, zBooleanValue, zBooleanValue2, zBooleanValue3, value4, (Function2) objMo12199O, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m164566g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* renamed from: j */
    public static final void m164552j(@NotNull InterfaceC5625s0<String> hotelId, @NotNull Function1<? super AffiliatesToast, Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC5625s0<String> interfaceC5625s0;
        int i16;
        final Function1<? super AffiliatesToast, Unit> function1;
        InterfaceC53426d3 interfaceC53426d3;
        ?? r94;
        AffiliatesToast affiliatesToast;
        final C36825ja c36825ja;
        final InterfaceC44157c interfaceC44157c;
        final Context context;
        final AbstractC74583o abstractC74583o;
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-16982071);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(hotelId) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        int i17 = i15;
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC5625s0 = hotelId;
            function1 = onDismiss;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-16982071, i17, -1, "com.eg.shareduicomponents.affiliate.addRemoveItemfromCollection.ui.ui.addToCollectionEntry.AddToCollectionEntry (AddToCollectionEntry.kt:51)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(hotelId, null, null, null, interfaceC3048aMo12172C, i17 & 14, 7);
            interfaceC5625s0 = hotelId;
            String str = (String) interfaceC53426d3M242495c.getValue();
            interfaceC3048aMo12172C.mo12271u(-534563211);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(str);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new AffiliatesPropertyContextInput(AbstractC46506w0.INSTANCE.m146518b(interfaceC53426d3M242495c.getValue()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            AffiliatesPropertyContextInput affiliatesPropertyContextInput = (AffiliatesPropertyContextInput) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            C36771f4 c36771f4 = C36771f4.f141304a;
            AffiliatesClientContextInput affiliatesClientContextInputM110173d = c36771f4.m110173d();
            int iHashCode = c36771f4.m110173d().hashCode();
            int iHashCode2 = affiliatesPropertyContextInput.hashCode();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(iHashCode);
            sb4.append(iHashCode2);
            final C60326d c60326dM180865a = C57807a.m180865a(affiliatesClientContextInputM110173d, affiliatesPropertyContextInput, sb4.toString(), C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())), interfaceC3048aMo12172C, 0, 0);
            InterfaceC53426d3 interfaceC53426d3M242495c2 = C77246a.m242495c(c60326dM180865a.m188255y3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c3 = C77246a.m242495c(c60326dM180865a.m188250t3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            final InterfaceC53426d3 interfaceC53426d3M242495c4 = C77246a.m242495c(c60326dM180865a.m188256z3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c5 = C77246a.m242495c(c60326dM180865a.m188251u3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c6 = C77246a.m242495c(c60326dM180865a.m188248r3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c7 = C77246a.m242495c(c60326dM180865a.m188253w3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c8 = C77246a.m242495c(c60326dM180865a.m188252v3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c9 = C77246a.m242495c(c60326dM180865a.m188249s3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c10 = C77246a.m242495c(c60326dM180865a.m188254x3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            C36825ja c36825ja2 = new C36825ja();
            InterfaceC44157c interfaceC44157c2 = (InterfaceC44157c) interfaceC3048aMo12172C.mo12231e(C44156b.m138993c());
            Context context2 = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            AbstractC74583o abstractC74583o2 = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            Object value = interfaceC53426d3M242495c2.getValue();
            interfaceC3048aMo12172C.mo12271u(-534507446);
            int i18 = i17 & 112;
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242495c2) | (i18 == 32) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242495c4) | interfaceC3048aMo12172C.mo12203Q(c60326dM180865a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                i16 = i18;
                function1 = onDismiss;
                interfaceC53426d3 = interfaceC53426d3M242495c10;
                r94 = 0;
                objMo12199O2 = new a(interfaceC53426d3M242495c2, function1, interfaceC53426d3M242495c4, c60326dM180865a, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            } else {
                i16 = i18;
                function1 = onDismiss;
                interfaceC53426d3 = interfaceC53426d3M242495c10;
                r94 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(value, (Function2) objMo12199O2, interfaceC3048aMo12172C, r94);
            interfaceC3048aMo12172C.mo12271u(-534502478);
            boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242495c4) | (i16 == 32 ? true : r94) | interfaceC3048aMo12172C.mo12203Q(c60326dM180865a);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: mj1.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C52323j.m164556n(function1, interfaceC53426d3M242495c4, c60326dM180865a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21020d.m61607a(r94, (Function0) objMo12199O3, interfaceC3048aMo12172C, r94, 1);
            interfaceC3048aMo12172C.mo12271u(-534498290);
            if (((Boolean) interfaceC53426d3M242495c2.getValue()).booleanValue()) {
                interfaceC3048aMo12172C.mo12271u(-534494782);
                boolean zMo12268t4 = interfaceC3048aMo12172C.mo12268t(c36825ja2) | interfaceC3048aMo12172C.mo12203Q(abstractC74583o2) | interfaceC3048aMo12172C.mo12203Q(interfaceC44157c2) | interfaceC3048aMo12172C.mo12203Q(context2) | interfaceC3048aMo12172C.mo12203Q(c60326dM180865a);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    c36825ja = c36825ja2;
                    interfaceC44157c = interfaceC44157c2;
                    context = context2;
                    abstractC74583o = abstractC74583o2;
                    objMo12199O4 = new Function0() { // from class: mj1.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C52323j.m164557o(c36825ja, abstractC74583o, interfaceC44157c, context, c60326dM180865a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                } else {
                    c36825ja = c36825ja2;
                    interfaceC44157c = interfaceC44157c2;
                    context = context2;
                    abstractC74583o = abstractC74583o2;
                }
                interfaceC3048aMo12172C.mo12262r();
                C27417s0.m81644b(true, null, (Function0) objMo12199O4, true, false, C76975c.m241308e(-1453065011, true, new b(interfaceC53426d3M242495c3, affiliatesPropertyContextInput, interfaceC53426d3M242495c5, interfaceC53426d3M242495c6, interfaceC53426d3M242495c8, interfaceC53426d3M242495c9, interfaceC53426d3, interfaceC53426d3M242495c7, interfaceC44157c, c36825ja, context, abstractC74583o, c60326dM180865a), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 199686, 18);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (((Boolean) interfaceC53426d3M242495c2.getValue()).booleanValue() && (affiliatesToast = (AffiliatesToast) interfaceC53426d3M242495c4.getValue()) != null) {
                EnumC68193r enumC68193r = EnumC68193r.f272843e;
                interfaceC3048aMo12172C.mo12271u(705448096);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: mj1.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C52323j.m164554l();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                Function0 function0 = (Function0) objMo12199O5;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(705449345);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c60326dM180865a);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: mj1.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C52323j.m164553k(c60326dM180865a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C27426x.m81660c(affiliatesToast, enumC68193r, null, function0, (Function0) objMo12199O6, interfaceC3048a2, 3120, 4);
                interfaceC3048aMo12172C = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mj1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52323j.m164555m(interfaceC5625s0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m164553k(C60326d c60326d) {
        c60326d.m188247M3(null);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m164554l() {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m164555m(InterfaceC5625s0 interfaceC5625s0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164552j(interfaceC5625s0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m164556n(Function1 function1, InterfaceC53426d3 interfaceC53426d3, C60326d c60326d) {
        function1.invoke(interfaceC53426d3.getValue());
        c60326d.m188246L3();
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m164557o(C36825ja c36825ja, AbstractC74583o abstractC74583o, InterfaceC44157c interfaceC44157c, Context context, C60326d c60326d) {
        c36825ja.m110314p3(abstractC74583o, interfaceC44157c, context, new Function0() { // from class: mj1.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C52323j.m164558p();
            }
        });
        c60326d.m188244J3();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m164558p() {
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m164559q(@NotNull final AbstractC87885a affiliateViews, @NotNull final AffiliatesClientContextInput affiliatesContext, @NotNull final AffiliatesPropertyContextInput propertyContextInput, final AffiliatesFormError affiliatesFormError, final AffiliatesFormError affiliatesFormError2, final boolean z14, final boolean z15, final boolean z16, final AffiliatesFormError affiliatesFormError3, @NotNull final Function2<? super AffiliatesButtonAction, Object, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(affiliateViews, "affiliateViews");
        Intrinsics.checkNotNullParameter(affiliatesContext, "affiliatesContext");
        Intrinsics.checkNotNullParameter(propertyContextInput, "propertyContextInput");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-273409799);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(affiliateViews) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesContext) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(propertyContextInput) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesFormError) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesFormError2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesFormError3) ? 67108864 : 33554432;
        }
        if ((805306368 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 536870912 : 268435456;
        }
        if ((306783379 & i15) == 306783378 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-273409799, i15, -1, "com.eg.shareduicomponents.affiliate.addRemoveItemfromCollection.ui.ui.addToCollectionEntry.getContent (AddToCollectionEntry.kt:190)");
            }
            if (Intrinsics.m123810e(affiliateViews, AbstractC87885a.c.f363786a)) {
                interfaceC3048aMo12172C.mo12271u(-380782681);
                C55268q.m171981b(null, affiliatesContext, new AffiliatesInitiateCollectionItemRequestInput(AbstractC46506w0.INSTANCE.m146518b(propertyContextInput)), null, null, null, false, null, null, null, z16, affiliatesFormError3, action, interfaceC3048aMo12172C, i15 & 112, (i15 >> 21) & 1022, 1017);
                interfaceC3048aMo12172C.mo12262r();
            } else if (affiliateViews instanceof AbstractC87885a.CreateNewCollection) {
                interfaceC3048aMo12172C.mo12271u(-380245885);
                C77854s.m244747H(((AbstractC87885a.CreateNewCollection) affiliateViews).getData(), affiliatesFormError, z14, action, interfaceC3048aMo12172C, ((i15 >> 6) & 112) | ((i15 >> 9) & 896) | ((i15 >> 18) & 7168), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(affiliateViews instanceof AbstractC87885a.AddRemoveCollectionItem)) {
                    interfaceC3048aMo12172C.mo12271u(-705020624);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-379905102);
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                AbstractC87885a.AddRemoveCollectionItem addRemoveCollectionItem = (AbstractC87885a.AddRemoveCollectionItem) affiliateViews;
                C44077w.m138537b(affiliatesContext, new AffiliatesInitiateAddOrRemoveCollectionItemRequestInput(companion.m146518b(addRemoveCollectionItem.m276437a().m122971f()), addRemoveCollectionItem.m276437a().m122970e(), companion.m146518b(propertyContextInput)), null, null, null, null, false, null, null, null, z15, affiliatesFormError2, action, interfaceC3048aMo12172C, (i15 >> 3) & 14, ((i15 >> 18) & 14) | ((i15 >> 9) & 112) | ((i15 >> 21) & 896), 1020);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mj1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52323j.m164560r(affiliateViews, affiliatesContext, propertyContextInput, affiliatesFormError, affiliatesFormError2, z14, z15, z16, affiliatesFormError3, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m164560r(AbstractC87885a abstractC87885a, AffiliatesClientContextInput affiliatesClientContextInput, AffiliatesPropertyContextInput affiliatesPropertyContextInput, AffiliatesFormError affiliatesFormError, AffiliatesFormError affiliatesFormError2, boolean z14, boolean z15, boolean z16, AffiliatesFormError affiliatesFormError3, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164559q(abstractC87885a, affiliatesClientContextInput, affiliatesPropertyContextInput, affiliatesFormError, affiliatesFormError2, z14, z15, z16, affiliatesFormError3, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m164561s(@NotNull final AffiliatesButtonAction action, final Object obj, @NotNull InterfaceC44157c toolboxSurveySurveySource, @NotNull C36825ja toolbarDuetSurveyViewModel, @NotNull Context localContext, @NotNull AbstractC74583o experimentProvider, @NotNull final C60326d viewModel) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(toolboxSurveySurveySource, "toolboxSurveySurveySource");
        Intrinsics.checkNotNullParameter(toolbarDuetSurveyViewModel, "toolbarDuetSurveyViewModel");
        Intrinsics.checkNotNullParameter(localContext, "localContext");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (action.getAffiliatesCloseAction() != null) {
            toolbarDuetSurveyViewModel.m110314p3(experimentProvider, toolboxSurveySurveySource, localContext, new Function0() { // from class: mj1.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C52323j.m164562t(viewModel, action, obj);
                }
            });
        }
        if (action.getAffiliatesBackAction() != null) {
            toolbarDuetSurveyViewModel.m110314p3(experimentProvider, toolboxSurveySurveySource, localContext, new Function0() { // from class: mj1.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C52323j.m164563u(viewModel, action, obj);
                }
            });
        }
        if (action.getAffiliatesBackAction() == null && action.getAffiliatesCloseAction() == null) {
            viewModel.m188238A3(action, obj);
        }
    }

    /* renamed from: t */
    public static final Unit m164562t(C60326d c60326d, AffiliatesButtonAction affiliatesButtonAction, Object obj) {
        c60326d.m188238A3(affiliatesButtonAction, obj);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m164563u(C60326d c60326d, AffiliatesButtonAction affiliatesButtonAction, Object obj) {
        c60326d.m188238A3(affiliatesButtonAction, obj);
        return Unit.f159932a;
    }
}
