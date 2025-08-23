package gb3;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nb3.C53929e;
import nd3.AbstractC54951c;
import nd3.AbstractC54968q;
import nd3.AbstractC54976y;
import nd3.C54952c0;
import nd3.EGDSToolBarActionIconElement;
import nd3.EGDSToolBarButtonIconSpecs;
import nd3.EGDSToolBarButtonLabelSpecs;
import nd3.EGDSToolBarButtonSpecs;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.C42774w;
import p607t1.C71327f;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSToolbarActionsV2.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ac\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aU\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016*\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0017*\u00020\u0015H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001f\u001a\u00020\u001e2\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a;\u0010\"\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\"\u0010#\u001a,\u0010(\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u000f2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010'\u001a\u00020&H\u0003ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a!\u0010+\u001a\u00020\u00172\b\u0010*\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b+\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-²\u0006\f\u0010!\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010!\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, m122960d2 = {"Lnd3/q;", "buttonType", "", "enabled", "Landroidx/compose/ui/Modifier;", "modifier", "Lnd3/d;", "iconElement", "", PillElement.JSON_PROPERTY_LABEL, "Lnd3/y;", "toolbarType", "Lkotlin/Function0;", "", "onClick", "", "onClickLabel", "e", "(Lnd3/q;ZLandroidx/compose/ui/Modifier;Lnd3/d;Ljava/lang/CharSequence;Lnd3/y;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lnd3/q;ZLandroidx/compose/ui/Modifier;Lnd3/d;Lnd3/y;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lnd3/o;", "Lkotlin/Pair;", "Ll2/h;", "l", "(Lnd3/o;Landroidx/compose/runtime/a;I)Lkotlin/Pair;", "m", "(Lnd3/o;Landroidx/compose/runtime/a;I)F", "", "cornerRadius", "Landroidx/compose/foundation/shape/d;", "k", "(Ljava/lang/Integer;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/shape/d;", "isPressed", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnd3/q;ZZLandroidx/compose/ui/Modifier;Lnd3/d;Landroidx/compose/runtime/a;II)V", "Lnd3/m;", "labelDimens", "Landroidx/compose/ui/graphics/Color;", "labelColor", "b", "(Ljava/lang/String;Lnd3/m;JLandroidx/compose/runtime/a;I)V", "elevation", "j", "(Ljava/lang/Integer;Lnd3/y;Landroidx/compose/runtime/a;I)F", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gb3.e */
/* loaded from: classes7.dex */
public final class C29276e {

    /* compiled from: EGDSToolbarActionsV2.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.e$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC54968q f108924d;

        /* renamed from: e */
        public final /* synthetic */ boolean f108925e;

        /* renamed from: f */
        public final /* synthetic */ boolean f108926f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f108927g;

        /* renamed from: h */
        public final /* synthetic */ EGDSToolBarActionIconElement f108928h;

        /* renamed from: i */
        public final /* synthetic */ int f108929i;

        /* renamed from: j */
        public final /* synthetic */ int f108930j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC54968q abstractC54968q, boolean z14, boolean z15, Modifier modifier, EGDSToolBarActionIconElement eGDSToolBarActionIconElement, int i14, int i15) {
            super(2);
            this.f108924d = abstractC54968q;
            this.f108925e = z14;
            this.f108926f = z15;
            this.f108927g = modifier;
            this.f108928h = eGDSToolBarActionIconElement;
            this.f108929i = i14;
            this.f108930j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29276e.m87132a(this.f108924d, this.f108925e, this.f108926f, this.f108927g, this.f108928h, interfaceC3048a, C53512x1.m167679a(this.f108929i | 1), this.f108930j);
        }
    }

    /* compiled from: EGDSToolbarActionsV2.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.e$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f108931d;

        /* renamed from: e */
        public final /* synthetic */ EGDSToolBarButtonLabelSpecs f108932e;

        /* renamed from: f */
        public final /* synthetic */ long f108933f;

        /* renamed from: g */
        public final /* synthetic */ int f108934g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, EGDSToolBarButtonLabelSpecs eGDSToolBarButtonLabelSpecs, long j14, int i14) {
            super(2);
            this.f108931d = str;
            this.f108932e = eGDSToolBarButtonLabelSpecs;
            this.f108933f = j14;
            this.f108934g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29276e.m87133b(this.f108931d, this.f108932e, this.f108933f, interfaceC3048a, C53512x1.m167679a(this.f108934g | 1));
        }
    }

    /* compiled from: EGDSToolbarActionsV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: gb3.e$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f108935d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f108936e;

        /* compiled from: EGDSToolbarActionsV2.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: gb3.e$c$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f108937d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(0);
                this.f108937d = function0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                this.f108937d.invoke();
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Function0<Unit> function0) {
            super(1);
            this.f108935d = str;
            this.f108936e = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "toolbarIconOnlyActionButton");
            C77035t.m241591A(semantics, this.f108935d, new a(this.f108936e));
        }
    }

    /* compiled from: EGDSToolbarActionsV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: gb3.e$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarActionIconElement f108938d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EGDSToolBarActionIconElement eGDSToolBarActionIconElement) {
            super(1);
            this.f108938d = eGDSToolBarActionIconElement;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            int iconResource;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "toolbarActionButtonIcon");
            C53929e c53929e = C53929e.f216213a;
            AbstractC54951c iconContent = this.f108938d.getIconContent();
            if (iconContent instanceof AbstractC54951c.Icon) {
                iconResource = ((AbstractC54951c.Icon) iconContent).getIconResource();
            } else if (iconContent instanceof AbstractC54951c.Badge) {
                iconResource = ((AbstractC54951c.Badge) iconContent).getIconResource();
            } else {
                if (!(iconContent instanceof AbstractC54951c.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                iconResource = C18376R.drawable.icon__favorite;
            }
            c53929e.m168949b(semantics, iconResource);
        }
    }

    /* compiled from: EGDSToolbarActionsV2.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.e$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC54968q f108939d;

        /* renamed from: e */
        public final /* synthetic */ boolean f108940e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f108941f;

        /* renamed from: g */
        public final /* synthetic */ EGDSToolBarActionIconElement f108942g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC54976y f108943h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f108944i;

        /* renamed from: j */
        public final /* synthetic */ String f108945j;

        /* renamed from: k */
        public final /* synthetic */ int f108946k;

        /* renamed from: l */
        public final /* synthetic */ int f108947l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC54968q abstractC54968q, boolean z14, Modifier modifier, EGDSToolBarActionIconElement eGDSToolBarActionIconElement, AbstractC54976y abstractC54976y, Function0<Unit> function0, String str, int i14, int i15) {
            super(2);
            this.f108939d = abstractC54968q;
            this.f108940e = z14;
            this.f108941f = modifier;
            this.f108942g = eGDSToolBarActionIconElement;
            this.f108943h = abstractC54976y;
            this.f108944i = function0;
            this.f108945j = str;
            this.f108946k = i14;
            this.f108947l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29276e.m87134c(this.f108939d, this.f108940e, this.f108941f, this.f108942g, this.f108943h, this.f108944i, this.f108945j, interfaceC3048a, C53512x1.m167679a(this.f108946k | 1), this.f108947l);
        }
    }

    /* compiled from: EGDSToolbarActionsV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: gb3.e$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarActionIconElement f108948d;

        /* renamed from: e */
        public final /* synthetic */ String f108949e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f108950f;

        /* compiled from: EGDSToolbarActionsV2.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: gb3.e$f$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f108951d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(0);
                this.f108951d = function0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                this.f108951d.invoke();
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(EGDSToolBarActionIconElement eGDSToolBarActionIconElement, String str, Function0<Unit> function0) {
            super(1);
            this.f108948d = eGDSToolBarActionIconElement;
            this.f108949e = str;
            this.f108950f = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            AbstractC54951c iconContent;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "toolbarActionButton");
            EGDSToolBarActionIconElement eGDSToolBarActionIconElement = this.f108948d;
            if (eGDSToolBarActionIconElement != null && (iconContent = eGDSToolBarActionIconElement.getIconContent()) != null) {
                if (iconContent instanceof AbstractC54951c.Icon) {
                    C53929e.f216213a.m168949b(semantics, ((AbstractC54951c.Icon) iconContent).getIconResource());
                } else if (iconContent instanceof AbstractC54951c.Badge) {
                    C53929e.f216213a.m168949b(semantics, ((AbstractC54951c.Badge) iconContent).getIconResource());
                }
            }
            C77035t.m241591A(semantics, this.f108949e, new a(this.f108950f));
        }
    }

    /* compiled from: EGDSToolbarActionsV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: gb3.e$g */
    public static final class g extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f108952d;

        /* renamed from: e */
        public final /* synthetic */ float f108953e;

        /* renamed from: f */
        public final /* synthetic */ EGDSToolBarButtonSpecs f108954f;

        /* renamed from: g */
        public final /* synthetic */ EGDSToolBarActionIconElement f108955g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC54968q f108956h;

        /* renamed from: i */
        public final /* synthetic */ boolean f108957i;

        /* renamed from: j */
        public final /* synthetic */ CharSequence f108958j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f108959k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(float f14, float f15, EGDSToolBarButtonSpecs eGDSToolBarButtonSpecs, EGDSToolBarActionIconElement eGDSToolBarActionIconElement, AbstractC54968q abstractC54968q, boolean z14, CharSequence charSequence, InterfaceC53426d3<Boolean> interfaceC53426d3) {
            super(3);
            this.f108952d = f14;
            this.f108953e = f15;
            this.f108954f = eGDSToolBarButtonSpecs;
            this.f108955g = eGDSToolBarActionIconElement;
            this.f108956h = abstractC54968q;
            this.f108957i = z14;
            this.f108958j = charSequence;
            this.f108959k = interfaceC53426d3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a, int i14) {
            AbstractC54951c iconContent;
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1556107059, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolBarActionButton.<anonymous> (EGDSToolbarActionsV2.kt:123)");
            }
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7566a = C2043r1.m7566a(companion, this.f108952d, this.f108953e);
            EGDSToolBarButtonSpecs eGDSToolBarButtonSpecs = this.f108954f;
            EGDSToolBarActionIconElement eGDSToolBarActionIconElement = this.f108955g;
            AbstractC54968q abstractC54968q = this.f108956h;
            boolean z14 = this.f108957i;
            CharSequence charSequence = this.f108958j;
            InterfaceC53426d3<Boolean> interfaceC53426d3 = this.f108959k;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, cVarM12806i, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7566a);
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
            EGDSToolBarButtonIconSpecs iconDimens = eGDSToolBarButtonSpecs.getIconDimens();
            int iconSpacing = iconDimens.getIconSpacing();
            interfaceC3048a.mo12271u(1093051850);
            float fM223050a = C71327f.m223050a(iconSpacing, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            C29276e.m87132a(abstractC54968q, z14, C29276e.m87137f(interfaceC53426d3), C2043r1.m7587v(C1998d1.m7352o(companion, 0.0f, 0.0f, fM223050a, 0.0f, 11, null), C42759h.m134762p(C71327f.m223050a(iconDimens.getIconSize(), interfaceC3048a, 0) * C57260b.m178530c(interfaceC3048a, 0))), (eGDSToolBarActionIconElement == null || (iconContent = eGDSToolBarActionIconElement.getIconContent()) == null) ? null : new EGDSToolBarActionIconElement(iconContent, eGDSToolBarActionIconElement.getIconContentDescription(), null, 4, null), interfaceC3048a, 0, 0);
            interfaceC3048a.mo12271u(1093076264);
            if (charSequence != null) {
                C29276e.m87133b(charSequence.toString(), eGDSToolBarButtonSpecs.getLabelDimens(), C54952c0.m171032b(abstractC54968q, z14, C29276e.m87137f(interfaceC53426d3), interfaceC3048a, 0), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSToolbarActionsV2.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.e$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC54968q f108960d;

        /* renamed from: e */
        public final /* synthetic */ boolean f108961e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f108962f;

        /* renamed from: g */
        public final /* synthetic */ EGDSToolBarActionIconElement f108963g;

        /* renamed from: h */
        public final /* synthetic */ CharSequence f108964h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC54976y f108965i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f108966j;

        /* renamed from: k */
        public final /* synthetic */ String f108967k;

        /* renamed from: l */
        public final /* synthetic */ int f108968l;

        /* renamed from: m */
        public final /* synthetic */ int f108969m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AbstractC54968q abstractC54968q, boolean z14, Modifier modifier, EGDSToolBarActionIconElement eGDSToolBarActionIconElement, CharSequence charSequence, AbstractC54976y abstractC54976y, Function0<Unit> function0, String str, int i14, int i15) {
            super(2);
            this.f108960d = abstractC54968q;
            this.f108961e = z14;
            this.f108962f = modifier;
            this.f108963g = eGDSToolBarActionIconElement;
            this.f108964h = charSequence;
            this.f108965i = abstractC54976y;
            this.f108966j = function0;
            this.f108967k = str;
            this.f108968l = i14;
            this.f108969m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29276e.m87136e(this.f108960d, this.f108961e, this.f108962f, this.f108963g, this.f108964h, this.f108965i, this.f108966j, this.f108967k, interfaceC3048a, C53512x1.m167679a(this.f108968l | 1), this.f108969m);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87132a(nd3.AbstractC54968q r21, boolean r22, boolean r23, androidx.compose.p019ui.Modifier r24, nd3.EGDSToolBarActionIconElement r25, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29276e.m87132a(nd3.q, boolean, boolean, androidx.compose.ui.Modifier, nd3.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m87133b(String str, EGDSToolBarButtonLabelSpecs eGDSToolBarButtonLabelSpecs, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1507578628);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(eGDSToolBarButtonLabelSpecs) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1507578628, i15, -1, "com.expediagroup.egds.components.core.composables.toolbar.ButtonLabel (EGDSToolbarActionsV2.kt:285)");
            }
            if (eGDSToolBarButtonLabelSpecs == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str, C3519q2.m15206a(Modifier.INSTANCE, "toolbarActionLabel"), j14, 0L, null, null, null, C42774w.m134876f(0), null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 1, 0, null, C7835a.m32277c(C72522f.f292892a.m228463L0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, 12582960 | (i15 & 14) | (i15 & 896), 3072, 56696);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(str, eGDSToolBarButtonLabelSpecs, j14, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0137  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87134c(@org.jetbrains.annotations.NotNull nd3.AbstractC54968q r35, boolean r36, androidx.compose.p019ui.Modifier r37, nd3.EGDSToolBarActionIconElement r38, @org.jetbrains.annotations.NotNull nd3.AbstractC54976y r39, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r40, java.lang.String r41, androidx.compose.runtime.InterfaceC3048a r42, int r43, int r44) {
        /*
            Method dump skipped, instructions count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29276e.m87134c(nd3.q, boolean, androidx.compose.ui.Modifier, nd3.d, nd3.y, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final boolean m87135d(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0121  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87136e(@org.jetbrains.annotations.NotNull nd3.AbstractC54968q r35, boolean r36, androidx.compose.p019ui.Modifier r37, nd3.EGDSToolBarActionIconElement r38, java.lang.CharSequence r39, @org.jetbrains.annotations.NotNull nd3.AbstractC54976y r40, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r41, java.lang.String r42, androidx.compose.runtime.InterfaceC3048a r43, int r44, int r45) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29276e.m87136e(nd3.q, boolean, androidx.compose.ui.Modifier, nd3.d, java.lang.CharSequence, nd3.y, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final boolean m87137f(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: j */
    public static final float m87141j(Integer num, AbstractC54976y abstractC54976y, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1398020559);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1398020559, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.buttonElevation (EGDSToolbarActionsV2.kt:300)");
        }
        int i15 = (i14 >> 3) & 14;
        if (C29278g.m87157h(abstractC54976y, interfaceC3048a, i15) && C29278g.m87156g(abstractC54976y, interfaceC3048a, i15) && num != null) {
            float fM223050a = C71327f.m223050a(num.intValue(), interfaceC3048a, i14 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM223050a;
        }
        float fM134762p = C42759h.m134762p(0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* renamed from: k */
    public static final RoundedCornerShape m87142k(Integer num, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-735498813);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-735498813, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.fetchButtonShape (EGDSToolbarActionsV2.kt:241)");
        }
        interfaceC3048a.mo12271u(17665968);
        C42759h c42759hM134760k = num == null ? null : C42759h.m134760k(C71327f.m223050a(num.intValue(), interfaceC3048a, 0));
        interfaceC3048a.mo12262r();
        RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(c42759hM134760k == null ? C18518c.f60317a.m48242R(interfaceC3048a, C18518c.f60318b) : c42759hM134760k.m134769v());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8720d;
    }

    @NotNull
    /* renamed from: l */
    public static final Pair<C42759h, C42759h> m87143l(@NotNull EGDSToolBarButtonSpecs eGDSToolBarButtonSpecs, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(eGDSToolBarButtonSpecs, "<this>");
        interfaceC3048a.mo12271u(-543520392);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-543520392, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.getButtonSizes (EGDSToolbarActionsV2.kt:226)");
        }
        float fM134762p = C42759h.m134762p(C71327f.m223050a(eGDSToolBarButtonSpecs.getHeight(), interfaceC3048a, 0) * C57260b.m178530c(interfaceC3048a, 0));
        Integer width = eGDSToolBarButtonSpecs.getWidth();
        C42759h c42759hM134760k = width == null ? null : C42759h.m134760k(C42759h.m134762p(C71327f.m223050a(width.intValue(), interfaceC3048a, 0) * C57260b.m178530c(interfaceC3048a, 0)));
        Pair<C42759h, C42759h> pair = new Pair<>(C42759h.m134760k(fM134762p), C42759h.m134760k(c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.INSTANCE.m134772c()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pair;
    }

    /* renamed from: m */
    public static final float m87144m(@NotNull EGDSToolBarButtonSpecs eGDSToolBarButtonSpecs, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(eGDSToolBarButtonSpecs, "<this>");
        interfaceC3048a.mo12271u(752487527);
        if (C3049b.m12463J()) {
            C3049b.m12472S(752487527, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.getHorizontalSpacing (EGDSToolbarActionsV2.kt:233)");
        }
        Integer horizontalSpacing = eGDSToolBarButtonSpecs.getHorizontalSpacing();
        C42759h c42759hM134760k = horizontalSpacing == null ? null : C42759h.m134760k(C71327f.m223050a(horizontalSpacing.intValue(), interfaceC3048a, 0));
        float fM134769v = c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.INSTANCE.m134772c();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134769v;
    }
}
