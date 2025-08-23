package gb3;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.AbstractC54967p;
import nd3.EGDSToolBarActionIcon;
import nd3.EGDSToolBarActionItem;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarButtonAttributes;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;

/* compiled from: EGDSToolBar.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u000b\u001a<\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001aÊ\u0001\u0010\u001f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00112\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u00042\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\u001f\u0010 \u001aY\u0010\"\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00072\u001b\b\u0002\u0010!\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\"\u0010#\u001aÁ\u0001\u0010$\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00112\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00072\u001b\b\u0002\u0010!\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b$\u0010%\u001aÊ\u0001\u0010(\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010'\u001a\u00020&2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00112\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00072\u0019\u0010\u001d\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\b\u0007H\u0003ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a(\u0010*\u001a\u00020\u00062\u0017\u0010!\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0003¢\u0006\u0004\b*\u0010+\u001a9\u0010-\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010,\u001a\u00020\u000b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b-\u0010.\u001a3\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u000b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b0\u00101\u001aY\u00107\u001a\u00020\u00062\u0006\u00102\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010,\u001a\u00020\u000b2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u00105\u001a\u00020\u00172\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0011H\u0003¢\u0006\u0004\b7\u00108\u001aY\u0010;\u001a\u00020\u00062\b\b\u0001\u0010:\u001a\u0002092\u0006\u0010,\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u00172\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00112\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0003¢\u0006\u0004\b;\u0010<\u001a\u001d\u0010=\u001a\u00020&2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0003¢\u0006\u0004\b=\u0010>\u001a*\u0010?\u001a\u00020&2\u0019\u0010\u001d\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\b\u0007H\u0003¢\u0006\u0004\b?\u0010@\u001a\u0017\u0010B\u001a\u00020&2\u0006\u0010A\u001a\u00020\u0017H\u0003¢\u0006\u0004\bB\u0010C\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006D"}, m122960d2 = {"Lnd3/f;", "toolbarAttributes", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/o1;", "", "Lkotlin/ExtensionFunctionType;", "flexibleContent", "b", "(Lnd3/f;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lnd3/x;", "type", "Lnd3/t;", "navigationIcon", "Lkotlin/Function0;", "onNavigationItemClick", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "", "rating", "navigationTitle", "", "navigationItemEnabled", "navigationIconContentDescription", "navigationOnClickLabel", "", "Lnd3/e;", "actions", "onActionItemClick", "d", "(Lnd3/x;Lnd3/t;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "actionItemsContent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lnd3/f;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "e", "(Lnd3/x;Lnd3/t;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "Ll2/h;", "endMargin", "j", "(Lnd3/x;Lnd3/t;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;FLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "h", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "toolbarType", "g", "(Ljava/util/List;Lnd3/x;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "action", PhoneLaunchActivity.TAG, "(Lnd3/e;Lnd3/x;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "iconType", "onClick", "iconContentDescription", "isEnabled", "onClickLabel", "i", "(Lnd3/t;Ljava/lang/String;Lnd3/x;Lkotlin/jvm/functions/Function0;Ljava/lang/String;ZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "", "iconRes", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILnd3/x;ZLandroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "r", "(Ljava/util/List;Landroidx/compose/runtime/a;I)F", "s", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)F", "hasNavLabel", "t", "(ZLandroidx/compose/runtime/a;I)F", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gb3.d */
/* loaded from: classes7.dex */
public final class C29275d {

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.d$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f108798d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54975x f108799e;

        /* renamed from: f */
        public final /* synthetic */ boolean f108800f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f108801g;

        /* renamed from: h */
        public final /* synthetic */ String f108802h;

        /* renamed from: i */
        public final /* synthetic */ String f108803i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f108804j;

        /* renamed from: k */
        public final /* synthetic */ int f108805k;

        /* renamed from: l */
        public final /* synthetic */ int f108806l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, EnumC54975x enumC54975x, boolean z14, Modifier modifier, String str, String str2, Function0<Unit> function0, int i15, int i16) {
            super(2);
            this.f108798d = i14;
            this.f108799e = enumC54975x;
            this.f108800f = z14;
            this.f108801g = modifier;
            this.f108802h = str;
            this.f108803i = str2;
            this.f108804j = function0;
            this.f108805k = i15;
            this.f108806l = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29275d.m87110a(this.f108798d, this.f108799e, this.f108800f, this.f108801g, this.f108802h, this.f108803i, this.f108804j, interfaceC3048a, C53512x1.m167679a(this.f108805k | 1), this.f108806l);
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnd3/e;", "action", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnd3/e;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: gb3.d$b */
    public static final class b extends Lambda implements Function1<EGDSToolBarActionItem, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarAttributes f108807d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EGDSToolBarAttributes eGDSToolBarAttributes) {
            super(1);
            this.f108807d = eGDSToolBarAttributes;
        }

        /* renamed from: a */
        public final void m87130a(@NotNull EGDSToolBarActionItem action) {
            Intrinsics.checkNotNullParameter(action, "action");
            for (EGDSToolBarActionItem eGDSToolBarActionItem : this.f108807d.m171050a()) {
                if (Intrinsics.m123810e(eGDSToolBarActionItem, action)) {
                    eGDSToolBarActionItem.m171038a().invoke();
                    return;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EGDSToolBarActionItem eGDSToolBarActionItem) {
            m87130a(eGDSToolBarActionItem);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.d$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarAttributes f108808d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f108809e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108810f;

        /* renamed from: g */
        public final /* synthetic */ int f108811g;

        /* renamed from: h */
        public final /* synthetic */ int f108812h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(EGDSToolBarAttributes eGDSToolBarAttributes, Modifier modifier, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f108808d = eGDSToolBarAttributes;
            this.f108809e = modifier;
            this.f108810f = function3;
            this.f108811g = i14;
            this.f108812h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29275d.m87111b(this.f108808d, this.f108809e, this.f108810f, interfaceC3048a, C53512x1.m167679a(this.f108811g | 1), this.f108812h);
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.d$d */
    public static final class d extends Lambda implements Function1<EGDSToolBarActionItem, Unit> {

        /* renamed from: d */
        public static final d f108813d = new d();

        public d() {
            super(1);
        }

        /* renamed from: a */
        public final void m87131a(@NotNull EGDSToolBarActionItem it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EGDSToolBarActionItem eGDSToolBarActionItem) {
            m87131a(eGDSToolBarActionItem);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: gb3.d$e */
    public static final class e extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSToolBarActionItem> f108814d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54975x f108815e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EGDSToolBarActionItem, Unit> f108816f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(List<EGDSToolBarActionItem> list, EnumC54975x enumC54975x, Function1<? super EGDSToolBarActionItem, Unit> function1) {
            super(3);
            this.f108814d = list;
            this.f108815e = enumC54975x;
            this.f108816f = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2035o1 ToolbarContainer, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(ToolbarContainer, "$this$ToolbarContainer");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(468850271, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.EGDSToolbar.<anonymous> (EGDSToolBar.kt:133)");
            }
            C29275d.m87116g(this.f108814d, this.f108815e, this.f108816f, interfaceC3048a, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.d$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC54975x f108817d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f108818e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f108819f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f108820g;

        /* renamed from: h */
        public final /* synthetic */ String f108821h;

        /* renamed from: i */
        public final /* synthetic */ String f108822i;

        /* renamed from: j */
        public final /* synthetic */ Float f108823j;

        /* renamed from: k */
        public final /* synthetic */ String f108824k;

        /* renamed from: l */
        public final /* synthetic */ boolean f108825l;

        /* renamed from: m */
        public final /* synthetic */ String f108826m;

        /* renamed from: n */
        public final /* synthetic */ String f108827n;

        /* renamed from: o */
        public final /* synthetic */ List<EGDSToolBarActionItem> f108828o;

        /* renamed from: p */
        public final /* synthetic */ Function1<EGDSToolBarActionItem, Unit> f108829p;

        /* renamed from: q */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108830q;

        /* renamed from: r */
        public final /* synthetic */ int f108831r;

        /* renamed from: s */
        public final /* synthetic */ int f108832s;

        /* renamed from: t */
        public final /* synthetic */ int f108833t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(EnumC54975x enumC54975x, EnumC54971t enumC54971t, Modifier modifier, Function0<Unit> function0, String str, String str2, Float f14, String str3, boolean z14, String str4, String str5, List<EGDSToolBarActionItem> list, Function1<? super EGDSToolBarActionItem, Unit> function1, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15, int i16) {
            super(2);
            this.f108817d = enumC54975x;
            this.f108818e = enumC54971t;
            this.f108819f = modifier;
            this.f108820g = function0;
            this.f108821h = str;
            this.f108822i = str2;
            this.f108823j = f14;
            this.f108824k = str3;
            this.f108825l = z14;
            this.f108826m = str4;
            this.f108827n = str5;
            this.f108828o = list;
            this.f108829p = function1;
            this.f108830q = function3;
            this.f108831r = i14;
            this.f108832s = i15;
            this.f108833t = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29275d.m87113d(this.f108817d, this.f108818e, this.f108819f, this.f108820g, this.f108821h, this.f108822i, this.f108823j, this.f108824k, this.f108825l, this.f108826m, this.f108827n, this.f108828o, this.f108829p, this.f108830q, interfaceC3048a, C53512x1.m167679a(this.f108831r | 1), C53512x1.m167679a(this.f108832s), this.f108833t);
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.d$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarAttributes f108834d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f108835e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108836f;

        /* renamed from: g */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108837g;

        /* renamed from: h */
        public final /* synthetic */ int f108838h;

        /* renamed from: i */
        public final /* synthetic */ int f108839i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(EGDSToolBarAttributes eGDSToolBarAttributes, Modifier modifier, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, int i14, int i15) {
            super(2);
            this.f108834d = eGDSToolBarAttributes;
            this.f108835e = modifier;
            this.f108836f = function3;
            this.f108837g = function32;
            this.f108838h = i14;
            this.f108839i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29275d.m87112c(this.f108834d, this.f108835e, this.f108836f, this.f108837g, interfaceC3048a, C53512x1.m167679a(this.f108838h | 1), this.f108839i);
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: gb3.d$h */
    public static final class h extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108840d;

        /* compiled from: EGDSToolBar.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: gb3.d$h$a */
        public static final class a extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108841d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                super(3);
                this.f108841d = function3;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2035o1 ToolBarActionsArea, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(ToolBarActionsArea, "$this$ToolBarActionsArea");
                if ((i14 & 14) == 0) {
                    i14 |= interfaceC3048a.mo12268t(ToolBarActionsArea) ? 4 : 2;
                }
                if ((i14 & 91) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1353096767, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.EGDSToolbar.<anonymous>.<anonymous> (EGDSToolBar.kt:244)");
                }
                Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> function3 = this.f108841d;
                if (function3 != null) {
                    function3.invoke(ToolBarActionsArea, interfaceC3048a, Integer.valueOf(i14 & 14));
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(3);
            this.f108840d = function3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2035o1 ToolbarContainer, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(ToolbarContainer, "$this$ToolbarContainer");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-425230267, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.EGDSToolbar.<anonymous> (EGDSToolBar.kt:243)");
            }
            C29275d.m87117h(C76975c.m241308e(-1353096767, true, new a(this.f108840d), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.d$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC54975x f108842d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f108843e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f108844f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f108845g;

        /* renamed from: h */
        public final /* synthetic */ String f108846h;

        /* renamed from: i */
        public final /* synthetic */ String f108847i;

        /* renamed from: j */
        public final /* synthetic */ Float f108848j;

        /* renamed from: k */
        public final /* synthetic */ String f108849k;

        /* renamed from: l */
        public final /* synthetic */ boolean f108850l;

        /* renamed from: m */
        public final /* synthetic */ String f108851m;

        /* renamed from: n */
        public final /* synthetic */ String f108852n;

        /* renamed from: o */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108853o;

        /* renamed from: p */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108854p;

        /* renamed from: q */
        public final /* synthetic */ int f108855q;

        /* renamed from: r */
        public final /* synthetic */ int f108856r;

        /* renamed from: s */
        public final /* synthetic */ int f108857s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(EnumC54975x enumC54975x, EnumC54971t enumC54971t, Modifier modifier, Function0<Unit> function0, String str, String str2, Float f14, String str3, boolean z14, String str4, String str5, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, int i14, int i15, int i16) {
            super(2);
            this.f108842d = enumC54975x;
            this.f108843e = enumC54971t;
            this.f108844f = modifier;
            this.f108845g = function0;
            this.f108846h = str;
            this.f108847i = str2;
            this.f108848j = f14;
            this.f108849k = str3;
            this.f108850l = z14;
            this.f108851m = str4;
            this.f108852n = str5;
            this.f108853o = function3;
            this.f108854p = function32;
            this.f108855q = i14;
            this.f108856r = i15;
            this.f108857s = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29275d.m87114e(this.f108842d, this.f108843e, this.f108844f, this.f108845g, this.f108846h, this.f108847i, this.f108848j, this.f108849k, this.f108850l, this.f108851m, this.f108852n, this.f108853o, this.f108854p, interfaceC3048a, C53512x1.m167679a(this.f108855q | 1), C53512x1.m167679a(this.f108856r), this.f108857s);
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.d$j */
    public static final class j extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<EGDSToolBarActionItem, Unit> f108858d;

        /* renamed from: e */
        public final /* synthetic */ EGDSToolBarActionItem f108859e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super EGDSToolBarActionItem, Unit> function1, EGDSToolBarActionItem eGDSToolBarActionItem) {
            super(0);
            this.f108858d = function1;
            this.f108859e = eGDSToolBarActionItem;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f108858d.invoke(this.f108859e);
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.d$k */
    public static final class k extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<EGDSToolBarActionItem, Unit> f108860d;

        /* renamed from: e */
        public final /* synthetic */ EGDSToolBarActionItem f108861e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(Function1<? super EGDSToolBarActionItem, Unit> function1, EGDSToolBarActionItem eGDSToolBarActionItem) {
            super(0);
            this.f108860d = function1;
            this.f108861e = eGDSToolBarActionItem;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f108860d.invoke(this.f108861e);
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.d$l */
    public static final class l extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<EGDSToolBarActionItem, Unit> f108862d;

        /* renamed from: e */
        public final /* synthetic */ EGDSToolBarActionItem f108863e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(Function1<? super EGDSToolBarActionItem, Unit> function1, EGDSToolBarActionItem eGDSToolBarActionItem) {
            super(0);
            this.f108862d = function1;
            this.f108863e = eGDSToolBarActionItem;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f108862d.invoke(this.f108863e);
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.d$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarActionItem f108864d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54975x f108865e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EGDSToolBarActionItem, Unit> f108866f;

        /* renamed from: g */
        public final /* synthetic */ int f108867g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(EGDSToolBarActionItem eGDSToolBarActionItem, EnumC54975x enumC54975x, Function1<? super EGDSToolBarActionItem, Unit> function1, int i14) {
            super(2);
            this.f108864d = eGDSToolBarActionItem;
            this.f108865e = enumC54975x;
            this.f108866f = function1;
            this.f108867g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29275d.m87115f(this.f108864d, this.f108865e, this.f108866f, interfaceC3048a, C53512x1.m167679a(this.f108867g | 1));
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.d$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108868d;

        /* renamed from: e */
        public final /* synthetic */ int f108869e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14) {
            super(2);
            this.f108868d = function3;
            this.f108869e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29275d.m87117h(this.f108868d, interfaceC3048a, C53512x1.m167679a(this.f108869e | 1));
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.d$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSToolBarActionItem> f108870d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54975x f108871e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EGDSToolBarActionItem, Unit> f108872f;

        /* renamed from: g */
        public final /* synthetic */ int f108873g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(List<EGDSToolBarActionItem> list, EnumC54975x enumC54975x, Function1<? super EGDSToolBarActionItem, Unit> function1, int i14) {
            super(2);
            this.f108870d = list;
            this.f108871e = enumC54975x;
            this.f108872f = function1;
            this.f108873g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29275d.m87116g(this.f108870d, this.f108871e, this.f108872f, interfaceC3048a, C53512x1.m167679a(this.f108873g | 1));
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.d$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC54971t f108874d;

        /* renamed from: e */
        public final /* synthetic */ String f108875e;

        /* renamed from: f */
        public final /* synthetic */ EnumC54975x f108876f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f108877g;

        /* renamed from: h */
        public final /* synthetic */ String f108878h;

        /* renamed from: i */
        public final /* synthetic */ boolean f108879i;

        /* renamed from: j */
        public final /* synthetic */ String f108880j;

        /* renamed from: k */
        public final /* synthetic */ int f108881k;

        /* renamed from: l */
        public final /* synthetic */ int f108882l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(EnumC54971t enumC54971t, String str, EnumC54975x enumC54975x, Function0<Unit> function0, String str2, boolean z14, String str3, int i14, int i15) {
            super(2);
            this.f108874d = enumC54971t;
            this.f108875e = str;
            this.f108876f = enumC54975x;
            this.f108877g = function0;
            this.f108878h = str2;
            this.f108879i = z14;
            this.f108880j = str3;
            this.f108881k = i14;
            this.f108882l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29275d.m87118i(this.f108874d, this.f108875e, this.f108876f, this.f108877g, this.f108878h, this.f108879i, this.f108880j, interfaceC3048a, C53512x1.m167679a(this.f108881k | 1), this.f108882l);
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: gb3.d$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f108883d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108884e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108885f;

        /* renamed from: g */
        public final /* synthetic */ float f108886g;

        /* renamed from: h */
        public final /* synthetic */ String f108887h;

        /* renamed from: i */
        public final /* synthetic */ String f108888i;

        /* renamed from: j */
        public final /* synthetic */ Float f108889j;

        /* renamed from: k */
        public final /* synthetic */ EnumC54975x f108890k;

        /* renamed from: l */
        public final /* synthetic */ EnumC54971t f108891l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f108892m;

        /* renamed from: n */
        public final /* synthetic */ String f108893n;

        /* renamed from: o */
        public final /* synthetic */ boolean f108894o;

        /* renamed from: p */
        public final /* synthetic */ String f108895p;

        /* compiled from: EGDSToolBar.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: gb3.d$q$a */
        public static final class a extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f108896d;

            /* renamed from: e */
            public final /* synthetic */ String f108897e;

            /* renamed from: f */
            public final /* synthetic */ Float f108898f;

            /* renamed from: g */
            public final /* synthetic */ EnumC54975x f108899g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, Float f14, EnumC54975x enumC54975x) {
                super(3);
                this.f108896d = str;
                this.f108897e = str2;
                this.f108898f = f14;
                this.f108899g = enumC54975x;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2035o1 ToolbarContent, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(ToolbarContent, "$this$ToolbarContent");
                if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(468535555, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolbarContainer.<anonymous>.<anonymous>.<anonymous> (EGDSToolBar.kt:274)");
                }
                String str = this.f108896d;
                if (str != null) {
                    C29277f.m87145a(str, this.f108897e, this.f108898f, this.f108899g, interfaceC3048a, 0);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: EGDSToolBar.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: gb3.d$q$b */
        public static final class b extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EnumC54971t f108900d;

            /* renamed from: e */
            public final /* synthetic */ String f108901e;

            /* renamed from: f */
            public final /* synthetic */ EnumC54975x f108902f;

            /* renamed from: g */
            public final /* synthetic */ Function0<Unit> f108903g;

            /* renamed from: h */
            public final /* synthetic */ String f108904h;

            /* renamed from: i */
            public final /* synthetic */ boolean f108905i;

            /* renamed from: j */
            public final /* synthetic */ String f108906j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(EnumC54971t enumC54971t, String str, EnumC54975x enumC54975x, Function0<Unit> function0, String str2, boolean z14, String str3) {
                super(3);
                this.f108900d = enumC54971t;
                this.f108901e = str;
                this.f108902f = enumC54975x;
                this.f108903g = function0;
                this.f108904h = str2;
                this.f108905i = z14;
                this.f108906j = str3;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2035o1 ToolbarContent, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(ToolbarContent, "$this$ToolbarContent");
                if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1286430916, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolbarContainer.<anonymous>.<anonymous>.<anonymous> (EGDSToolBar.kt:284)");
                }
                C29275d.m87118i(this.f108900d, this.f108901e, this.f108902f, this.f108903g, this.f108904h, this.f108905i, this.f108906j, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(String str, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, float f14, String str2, String str3, Float f15, EnumC54975x enumC54975x, EnumC54971t enumC54971t, Function0<Unit> function0, String str4, boolean z14, String str5) {
            super(2);
            this.f108883d = str;
            this.f108884e = function3;
            this.f108885f = function32;
            this.f108886g = f14;
            this.f108887h = str2;
            this.f108888i = str3;
            this.f108889j = f15;
            this.f108890k = enumC54975x;
            this.f108891l = enumC54971t;
            this.f108892m = function0;
            this.f108893n = str4;
            this.f108894o = z14;
            this.f108895p = str5;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1963763824, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolbarContainer.<anonymous>.<anonymous> (EGDSToolBar.kt:271)");
            }
            String str = this.f108883d;
            C29277f.m87146b(C76975c.m241308e(468535555, true, new a(this.f108887h, this.f108888i, this.f108889j, this.f108890k), interfaceC3048a, 54), C76975c.m241308e(1286430916, true, new b(this.f108891l, this.f108883d, this.f108890k, this.f108892m, this.f108893n, this.f108894o, this.f108895p), interfaceC3048a, 54), this.f108884e, this.f108885f, C29275d.m87129t(!(str == null || str.length() == 0), interfaceC3048a, 0), this.f108886g, interfaceC3048a, 54, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.d$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC54975x f108907d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f108908e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f108909f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f108910g;

        /* renamed from: h */
        public final /* synthetic */ String f108911h;

        /* renamed from: i */
        public final /* synthetic */ String f108912i;

        /* renamed from: j */
        public final /* synthetic */ Float f108913j;

        /* renamed from: k */
        public final /* synthetic */ float f108914k;

        /* renamed from: l */
        public final /* synthetic */ String f108915l;

        /* renamed from: m */
        public final /* synthetic */ boolean f108916m;

        /* renamed from: n */
        public final /* synthetic */ String f108917n;

        /* renamed from: o */
        public final /* synthetic */ String f108918o;

        /* renamed from: p */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108919p;

        /* renamed from: q */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108920q;

        /* renamed from: r */
        public final /* synthetic */ int f108921r;

        /* renamed from: s */
        public final /* synthetic */ int f108922s;

        /* renamed from: t */
        public final /* synthetic */ int f108923t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(EnumC54975x enumC54975x, EnumC54971t enumC54971t, Modifier modifier, Function0<Unit> function0, String str, String str2, Float f14, float f15, String str3, boolean z14, String str4, String str5, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, int i14, int i15, int i16) {
            super(2);
            this.f108907d = enumC54975x;
            this.f108908e = enumC54971t;
            this.f108909f = modifier;
            this.f108910g = function0;
            this.f108911h = str;
            this.f108912i = str2;
            this.f108913j = f14;
            this.f108914k = f15;
            this.f108915l = str3;
            this.f108916m = z14;
            this.f108917n = str4;
            this.f108918o = str5;
            this.f108919p = function3;
            this.f108920q = function32;
            this.f108921r = i14;
            this.f108922s = i15;
            this.f108923t = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29275d.m87119j(this.f108907d, this.f108908e, this.f108909f, this.f108910g, this.f108911h, this.f108912i, this.f108913j, this.f108914k, this.f108915l, this.f108916m, this.f108917n, this.f108918o, this.f108919p, this.f108920q, interfaceC3048a, C53512x1.m167679a(this.f108921r | 1), C53512x1.m167679a(this.f108922s), this.f108923t);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87110a(int r17, nd3.EnumC54975x r18, boolean r19, androidx.compose.p019ui.Modifier r20, java.lang.String r21, java.lang.String r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29275d.m87110a(int, nd3.x, boolean, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87111b(@org.jetbrains.annotations.NotNull nd3.EGDSToolBarAttributes r23, androidx.compose.p019ui.Modifier r24, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29275d.m87111b(nd3.f, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87112c(@org.jetbrains.annotations.NotNull nd3.EGDSToolBarAttributes r23, androidx.compose.p019ui.Modifier r24, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r25, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29275d.m87112c(nd3.f, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0136  */
    @kotlin.Deprecated
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87113d(@org.jetbrains.annotations.NotNull nd3.EnumC54975x r30, @org.jetbrains.annotations.NotNull nd3.EnumC54971t r31, androidx.compose.p019ui.Modifier r32, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r33, java.lang.String r34, java.lang.String r35, java.lang.Float r36, java.lang.String r37, boolean r38, java.lang.String r39, java.lang.String r40, java.util.List<nd3.EGDSToolBarActionItem> r41, kotlin.jvm.functions.Function1<? super nd3.EGDSToolBarActionItem, kotlin.Unit> r42, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r43, androidx.compose.runtime.InterfaceC3048a r44, int r45, int r46, int r47) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29275d.m87113d(nd3.x, nd3.t, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, java.lang.Float, java.lang.String, boolean, java.lang.String, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0137  */
    @kotlin.Deprecated
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87114e(@org.jetbrains.annotations.NotNull nd3.EnumC54975x r32, @org.jetbrains.annotations.NotNull nd3.EnumC54971t r33, androidx.compose.p019ui.Modifier r34, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r35, java.lang.String r36, java.lang.String r37, java.lang.Float r38, java.lang.String r39, boolean r40, java.lang.String r41, java.lang.String r42, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r43, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r44, androidx.compose.runtime.InterfaceC3048a r45, int r46, int r47, int r48) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29275d.m87114e(nd3.x, nd3.t, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, java.lang.Float, java.lang.String, boolean, java.lang.String, java.lang.String, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: f */
    public static final void m87115f(EGDSToolBarActionItem eGDSToolBarActionItem, EnumC54975x enumC54975x, Function1<? super EGDSToolBarActionItem, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        EnumC54975x enumC54975x2 = enumC54975x;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(680896545);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSToolBarActionItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC54975x2) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(680896545, i15, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolBarActions (EGDSToolBar.kt:341)");
            }
            AbstractC54967p abstractC54967pM87147c = C29277f.m87147c(enumC54975x2, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            String title = eGDSToolBarActionItem.getTitle();
            if (title == null) {
                title = "";
            }
            if (title.length() == 0) {
                interfaceC3048aMo12172C.mo12271u(-2042164986);
                Integer iconResource = eGDSToolBarActionItem.getIconResource();
                if (iconResource != null) {
                    int iIntValue = iconResource.intValue();
                    boolean isEnabled = eGDSToolBarActionItem.getIsEnabled();
                    String contentDescription = eGDSToolBarActionItem.getContentDescription();
                    String onClickLabel = eGDSToolBarActionItem.getOnClickLabel();
                    interfaceC3048aMo12172C.mo12271u(-658983529);
                    boolean z14 = ((i15 & 896) == 256) | ((i15 & 14) == 4);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new j(function1, eGDSToolBarActionItem);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m87110a(iIntValue, enumC54975x2, isEnabled, null, contentDescription, onClickLabel, (Function0) objMo12199O, interfaceC3048aMo12172C, i15 & 112, 8);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                }
                interfaceC3048aMo12172C.mo12262r();
                enumC54975x2 = enumC54975x;
            } else {
                int i16 = i15;
                if (eGDSToolBarActionItem.getIconResource() != null) {
                    interfaceC3048aMo12172C.mo12271u(-2041675558);
                    EGDSToolBarButtonAttributes eGDSToolBarButtonAttributes = new EGDSToolBarButtonAttributes(abstractC54967pM87147c, eGDSToolBarActionItem.getIsEnabled(), new EGDSToolBarActionIcon(eGDSToolBarActionItem.getIconResource(), eGDSToolBarActionItem.getContentDescription(), null, 4, null), eGDSToolBarActionItem.getTitle());
                    interfaceC3048aMo12172C.mo12271u(2012363416);
                    boolean z15 = ((i16 & 896) == 256) | ((i16 & 14) == 4);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new k(function1, eGDSToolBarActionItem);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    enumC54975x2 = enumC54975x;
                    C29274c.m87100e(eGDSToolBarButtonAttributes, enumC54975x2, (Function0) objMo12199O2, null, eGDSToolBarActionItem.getOnClickLabel(), interfaceC3048aMo12172C, (i16 & 112) | 8, 8);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-2041108196);
                    EGDSToolBarButtonAttributes eGDSToolBarButtonAttributes2 = new EGDSToolBarButtonAttributes(abstractC54967pM87147c, eGDSToolBarActionItem.getIsEnabled(), null, eGDSToolBarActionItem.getTitle(), 4, null);
                    interfaceC3048aMo12172C.mo12271u(2012378680);
                    boolean z16 = ((i16 & 896) == 256) | ((i16 & 14) == 4);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new l(function1, eGDSToolBarActionItem);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    enumC54975x2 = enumC54975x;
                    C29274c.m87100e(eGDSToolBarButtonAttributes2, enumC54975x2, (Function0) objMo12199O3, null, eGDSToolBarActionItem.getOnClickLabel(), interfaceC3048aMo12172C, (i16 & 112) | 8, 8);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new m(eGDSToolBarActionItem, enumC54975x2, function1, i14));
        }
    }

    /* renamed from: g */
    public static final void m87116g(List<EGDSToolBarActionItem> list, EnumC54975x enumC54975x, Function1<? super EGDSToolBarActionItem, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1546698355);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1546698355, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolBarActionsArea (EGDSToolBar.kt:322)");
        }
        C2008g.e eVarM7422c = C2008g.f10113a.m7422c();
        InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), "toolbarActionItems");
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7422c, cVarM12806i, interfaceC3048aMo12172C, 54);
        int i15 = 0;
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2038p1 c2038p1 = C2038p1.f10238a;
        interfaceC3048aMo12172C.mo12271u(-1539042891);
        for (Object obj : list) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            m87115f((EGDSToolBarActionItem) obj, enumC54975x, function1, interfaceC3048aMo12172C, i14 & 1008);
            i15 = i16;
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new o(list, enumC54975x, function1, i14));
        }
    }

    /* renamed from: h */
    public static final void m87117h(Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(838981907);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function3) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(838981907, i15, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolBarActionsArea (EGDSToolBar.kt:306)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g.e eVarM7422c = C2008g.f10113a.m7422c();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), "toolbarActionItemsContentArea");
            int i16 = ((i15 << 9) & 7168) | 438;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7422c, cVarM12806i, interfaceC3048aMo12172C, 54);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            function3.invoke(C2038p1.f10238a, interfaceC3048aMo12172C, Integer.valueOf(((i16 >> 6) & 112) | 6));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new n(function3, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0114  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87118i(nd3.EnumC54971t r24, java.lang.String r25, nd3.EnumC54975x r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, java.lang.String r28, boolean r29, java.lang.String r30, androidx.compose.runtime.InterfaceC3048a r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29275d.m87118i(nd3.t, java.lang.String, nd3.x, kotlin.jvm.functions.Function0, java.lang.String, boolean, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0120  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87119j(nd3.EnumC54975x r32, nd3.EnumC54971t r33, androidx.compose.p019ui.Modifier r34, kotlin.jvm.functions.Function0<kotlin.Unit> r35, java.lang.String r36, java.lang.String r37, java.lang.Float r38, float r39, java.lang.String r40, boolean r41, java.lang.String r42, java.lang.String r43, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r44, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, int r47, int r48, int r49) {
        /*
            Method dump skipped, instructions count: 838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29275d.m87119j(nd3.x, nd3.t, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, java.lang.Float, float, java.lang.String, boolean, java.lang.String, java.lang.String, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float m87127r(java.util.List<nd3.EGDSToolBarActionItem> r3, androidx.compose.runtime.InterfaceC3048a r4, int r5) {
        /*
            r0 = -1453326482(0xffffffffa95fff6e, float:-4.9737497E-14)
            r4.mo12271u(r0)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "com.expediagroup.egds.components.core.composables.toolbar.actionEndMarginInnerHoriz (EGDSToolBar.kt:452)"
            androidx.compose.runtime.C3049b.m12472S(r0, r5, r1, r2)
        L12:
            r5 = r3
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L41
            java.lang.Object r3 = kotlin.collections.CollectionsKt.m123304G0(r3)
            nd3.e r3 = (nd3.EGDSToolBarActionItem) r3
            java.lang.String r3 = r3.getTitle()
            if (r3 != 0) goto L29
            java.lang.String r3 = ""
        L29:
            int r3 = r3.length()
            if (r3 != 0) goto L41
            r3 = -2140564906(0xffffffff80699256, float:-9.695223E-39)
            r4.mo12271u(r3)
            com.expediagroup.egds.tokens.c r3 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r5 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r3 = r3.m48161G6(r4, r5)
            r4.mo12262r()
            goto L52
        L41:
            r3 = -2140484151(0xffffffff806acdc9, float:-9.808384E-39)
            r4.mo12271u(r3)
            com.expediagroup.egds.tokens.c r3 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r5 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r3 = r3.m48169H6(r4, r5)
            r4.mo12262r()
        L52:
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto L5b
            androidx.compose.runtime.C3049b.m12471R()
        L5b:
            r4.mo12262r()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29275d.m87127r(java.util.List, androidx.compose.runtime.a, int):float");
    }

    /* renamed from: s */
    public static final float m87128s(Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1399604909);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1399604909, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.actionEndMarginInnerHoriz (EGDSToolBar.kt:461)");
        }
        interfaceC3048a.mo12271u(900789296);
        C42759h c42759hM134760k = function3 == null ? null : C42759h.m134760k(C18518c.f60317a.m48161G6(interfaceC3048a, C18518c.f60318b));
        interfaceC3048a.mo12262r();
        float fM48169H6 = c42759hM134760k == null ? C18518c.f60317a.m48169H6(interfaceC3048a, C18518c.f60318b) : c42759hM134760k.m134769v();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48169H6;
    }

    /* renamed from: t */
    public static final float m87129t(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48161G6;
        interfaceC3048a.mo12271u(143671127);
        if (C3049b.m12463J()) {
            C3049b.m12472S(143671127, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.actionStartMarginInnerHoriz (EGDSToolBar.kt:469)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-789003358);
            fM48161G6 = C18518c.f60317a.m48169H6(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-788940273);
            fM48161G6 = C18518c.f60317a.m48161G6(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48161G6;
    }
}
