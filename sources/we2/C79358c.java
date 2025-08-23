package we2;

import android.annotation.SuppressLint;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import cd2.AbstractC7937n1;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import du3.C23268a;
import ge.EgdsButton;
import ge.EgdsStandardMessagingCard;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p607t1.C71326e;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;
import s72.C68042r;
import tz2.InterfaceC74590v;
import we2.C79358c;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: SoldOutCard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aD\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0083\u0001\u0010\u0012\u001a\u00020\u00072\u001b\b\u0002\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0002\b\r2\u001b\b\u0002\u0010\u000f\u001a\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0002\b\r2\u001b\b\u0002\u0010\u0010\u001a\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0002\b\r2\u001b\b\u0002\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcd2/n1$m;", "item", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcd2/n1$m;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/q;", "Lkotlin/ExtensionFunctionType;", IconElement.JSON_PROPERTY_ICON, "heading", "description", "button", "e", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: we2.c */
/* loaded from: classes19.dex */
public final class C79358c {

    /* compiled from: SoldOutCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.soldout.SoldOutCardKt$SoldOutCard$1$1", m123675f = "SoldOutCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: we2.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f327156d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC7937n1.m f327157e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f327158f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7937n1.m mVar, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f327157e = mVar;
            this.f327158f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f327157e, this.f327158f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f327156d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ClientSideImpressionEventAnalytics analytics = this.f327157e.getData().getAnalytics();
            if (analytics != null) {
                InterfaceC74590v.a.m234672f(this.f327158f, analytics.getReferrerId(), analytics.getLinkName(), analytics.getEvent(), null, 8, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SoldOutCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: we2.c$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7937n1.m f327159d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f327160e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f327161f;

        /* compiled from: SoldOutCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: we2.c$b$a */
        public static final class a implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC7937n1.m f327162d;

            public a(AbstractC7937n1.m mVar) {
                this.f327162d = mVar;
            }

            /* renamed from: a */
            public final void m250117a(InterfaceC2039q SoldOutView, InterfaceC3048a interfaceC3048a, int i14) {
                InterfaceC3048a interfaceC3048a2;
                EnumC59867a enumC59867aM213507b;
                EgdsStandardMessagingCard.Graphic graphic;
                EgdsStandardMessagingCard.OnIcon onIcon;
                Intrinsics.checkNotNullParameter(SoldOutView, "$this$SoldOutView");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1926009219, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.soldout.SoldOutCard.<anonymous>.<anonymous> (SoldOutCard.kt:70)");
                }
                EgdsStandardMessagingCard content = this.f327162d.getData().getContent();
                Icon icon = (content == null || (graphic = content.getGraphic()) == null || (onIcon = graphic.getOnIcon()) == null) ? null : onIcon.getIcon();
                if (icon != null) {
                    Integer numM195972m = C62963h.m195972m(icon.getToken(), null, interfaceC3048a, 0, 1);
                    interfaceC3048a.mo12271u(29935233);
                    if (numM195972m != null) {
                        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(numM195972m.intValue(), interfaceC3048a, 0);
                        uh1 size = icon.getSize();
                        if (size == null || (enumC59867aM213507b = C68031g.m213507b(size)) == null) {
                            enumC59867aM213507b = EnumC59867a.f237977h;
                        }
                        interfaceC3048a2 = interfaceC3048a;
                        C18470y.m46501b(abstractC31158cM223049c, enumC59867aM213507b, null, icon.getDescription(), C68032h.m213511b(icon.getTheme()), interfaceC3048a2, 0, 4);
                    } else {
                        interfaceC3048a2 = interfaceC3048a;
                    }
                    interfaceC3048a2.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
                m250117a(interfaceC2039q, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: SoldOutCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: we2.c$b$b, reason: collision with other inner class name */
        public static final class C90287b implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC7937n1.m f327163d;

            public C90287b(AbstractC7937n1.m mVar) {
                this.f327163d = mVar;
            }

            /* renamed from: a */
            public final void m250118a(InterfaceC2039q SoldOutView, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(SoldOutView, "$this$SoldOutView");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-658307230, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.soldout.SoldOutCard.<anonymous>.<anonymous> (SoldOutCard.kt:83)");
                }
                EgdsStandardMessagingCard content = this.f327163d.getData().getContent();
                String heading = content != null ? content.getHeading() : null;
                if (heading != null) {
                    C33519j.Companion companion = C33519j.INSTANCE;
                    C18400a1.m45685a(C3519q2.m15206a(C2043r1.m7565I(Modifier.INSTANCE, null, false, 3, null), "sold out heading"), new EGDSTypographyAttributes(heading, null, true, null, C33519j.m99518h(companion.m99525a()), companion.m99525a(), 10, null), AbstractC52077e.u.f208350b, interfaceC3048a, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.u.f208359k << 6), 0);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
                m250118a(interfaceC2039q, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: SoldOutCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: we2.c$b$c */
        public static final class c implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC7937n1.m f327164d;

            public c(AbstractC7937n1.m mVar) {
                this.f327164d = mVar;
            }

            /* renamed from: a */
            public final void m250119a(InterfaceC2039q SoldOutView, InterfaceC3048a interfaceC3048a, int i14) {
                InterfaceC3048a interfaceC3048a2;
                Intrinsics.checkNotNullParameter(SoldOutView, "$this$SoldOutView");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1052343617, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.soldout.SoldOutCard.<anonymous>.<anonymous> (SoldOutCard.kt:99)");
                }
                EgdsStandardMessagingCard content = this.f327164d.getData().getContent();
                String message = content != null ? content.getMessage() : null;
                if (message != null) {
                    interfaceC3048a.mo12271u(29977980);
                    if (message.length() > 0) {
                        interfaceC3048a2 = interfaceC3048a;
                        C18465v0.m46468a(message, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b), 1, null), "sold out message"), 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 56);
                    } else {
                        interfaceC3048a2 = interfaceC3048a;
                    }
                    interfaceC3048a2.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
                m250119a(interfaceC2039q, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: SoldOutCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: we2.c$b$d */
        public static final class d implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC7937n1.m f327165d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f327166e;

            /* renamed from: f */
            public final /* synthetic */ Function1<AbstractC7918j1, Unit> f327167f;

            /* JADX WARN: Multi-variable type inference failed */
            public d(AbstractC7937n1.m mVar, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC7918j1, Unit> function1) {
                this.f327165d = mVar;
                this.f327166e = interfaceC74590v;
                this.f327167f = function1;
            }

            /* renamed from: h */
            public static final Unit m250121h(InterfaceC74590v interfaceC74590v, EgdsButton egdsButton, Function1 function1) {
                EgdsButton.Analytics analytics = egdsButton.getAnalytics();
                C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
                function1.invoke(new AbstractC7918j1.d(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI("Edit search"), null, 2, null)));
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m250122g(InterfaceC2039q SoldOutView, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(SoldOutView, "$this$SoldOutView");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1531972832, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.soldout.SoldOutCard.<anonymous>.<anonymous> (SoldOutCard.kt:111)");
                }
                final EgdsButton egdsButton = this.f327165d.getData().getEgdsButton();
                if (egdsButton != null) {
                    final InterfaceC74590v interfaceC74590v = this.f327166e;
                    final Function1<AbstractC7918j1, Unit> function1 = this.f327167f;
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "editButton");
                    AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
                    String primary = egdsButton.getPrimary();
                    if (primary == null) {
                        primary = "";
                    }
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(secondary, null, primary, false, false, false, null, 122, null);
                    interfaceC3048a.mo12271u(-447927995);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(egdsButton) | interfaceC3048a.mo12268t(function1);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: we2.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C79358c.b.d.m250121h(interfaceC74590v, egdsButton, function1);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a, 384, 8);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
                m250122g(interfaceC2039q, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC7937n1.m mVar, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC7918j1, Unit> function1) {
            this.f327159d = mVar;
            this.f327160e = interfaceC74590v;
            this.f327161f = function1;
        }

        /* renamed from: a */
        public final void m250116a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-54675553, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.soldout.SoldOutCard.<anonymous> (SoldOutCard.kt:68)");
            }
            C79358c.m250114e(C76975c.m241308e(1926009219, true, new a(this.f327159d), interfaceC3048a, 54), C76975c.m241308e(-658307230, true, new C90287b(this.f327159d), interfaceC3048a, 54), C76975c.m241308e(1052343617, true, new c(this.f327159d), interfaceC3048a, 54), C76975c.m241308e(-1531972832, true, new d(this.f327159d, this.f327160e, this.f327161f), interfaceC3048a, 54), interfaceC3048a, 3510, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m250116a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m250112c(@org.jetbrains.annotations.NotNull final cd2.AbstractC7937n1.m r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: we2.C79358c.m250112c(cd2.n1$m, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m250113d(AbstractC7937n1.m mVar, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m250112c(mVar, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: e */
    public static final void m250114e(Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function32, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function33, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function34, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1814835936);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(function3) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function32) ? 32 : 16;
        }
        int i19 = i15 & 4;
        if (i19 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function33) ? 256 : 128;
        }
        int i24 = i15 & 8;
        if (i24 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function34) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                function3 = null;
            }
            if (i18 != 0) {
                function32 = null;
            }
            if (i19 != 0) {
                function33 = null;
            }
            if (i24 != 0) {
                function34 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1814835936, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.soldout.SoldOutView (SoldOutCard.kt:145)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i25 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i25));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7436q(c18518c.m48517z5(interfaceC3048aMo12172C, i25), companion2.m12806i()), companion2.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            interfaceC3048aMo12172C.mo12271u(79006309);
            if (function3 != null) {
                function3.invoke(c2044s, interfaceC3048aMo12172C, Integer.valueOf(((i16 << 3) & 112) | 6));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(79007269);
            if (function32 != null) {
                function32.invoke(c2044s, interfaceC3048aMo12172C, Integer.valueOf((i16 & 112) | 6));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(79008357);
            if (function33 != null) {
                function33.invoke(c2044s, interfaceC3048aMo12172C, Integer.valueOf(((i16 >> 3) & 112) | 6));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(79009285);
            if (function34 != null) {
                function34.invoke(c2044s, interfaceC3048aMo12172C, Integer.valueOf(6 | ((i16 >> 6) & 112)));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function35 = function3;
        final Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function36 = function32;
        final Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function37 = function33;
        final Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function38 = function34;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: we2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79358c.m250115f(function35, function36, function37, function38, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m250115f(Function3 function3, Function3 function32, Function3 function33, Function3 function34, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m250114e(function3, function32, function33, function34, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
