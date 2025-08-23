package p93;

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
import androidx.compose.foundation.layout.C2049t1;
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
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.tokens.C18518c;
import fd3.EnumC27031b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import q93.C62138a;
import s93.AbstractC68098a;
import s93.AbstractC68099b;

/* compiled from: EGDSTeamViewHeading.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ax\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001ap\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00142\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a!\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a8\u0010\u001e\u001a\u00020\u00062\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\fH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a3\u0010#\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\f2\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00060\u000e¢\u0006\u0002\b!H\u0003ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a%\u0010%\u001a\u00020\u0006*\u00020 2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b%\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006'"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "heading", "subheading", "Lkotlin/Function0;", "", "actionContent", "Ls93/b;", "toolBarPadding", "Lfd3/b;", "pageMargin", "Ll2/h;", "additionalContentSpacing", "Lkotlin/Function1;", "additionalContent", "b", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ls93/b;Lfd3/b;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "", "topPadding", "Ls93/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Ljava/lang/String;Ls93/a;Lfd3/b;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "d", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "g", "(ZLandroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "(Ls93/b;Landroidx/compose/runtime/a;I)V", "margins", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/o1;", "Lkotlin/ExtensionFunctionType;", "content", "h", "(FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "e", "(Landroidx/compose/foundation/layout/o1;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "app-shell_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p93.b */
/* loaded from: classes7.dex */
public final class C59783b {

    /* compiled from: EGDSTeamViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: p93.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<C42759h, InterfaceC3048a, Integer, Unit> f237516d;

        /* renamed from: e */
        public final /* synthetic */ float f237517e;

        /* renamed from: f */
        public final /* synthetic */ float f237518f;

        /* renamed from: g */
        public final /* synthetic */ int f237519g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function3<? super C42759h, ? super InterfaceC3048a, ? super Integer, Unit> function3, float f14, float f15, int i14) {
            super(2);
            this.f237516d = function3;
            this.f237517e = f14;
            this.f237518f = f15;
            this.f237519g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59783b.m186912a(this.f237516d, this.f237517e, this.f237518f, interfaceC3048a, C53512x1.m167679a(this.f237519g | 1));
        }
    }

    /* compiled from: EGDSTeamViewHeading.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: p93.b$b */
    public static final class b extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f237520d;

        /* renamed from: e */
        public final /* synthetic */ String f237521e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f237522f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, String str2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(3);
            this.f237520d = str;
            this.f237521e = str2;
            this.f237522f = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2035o1 ViewHeadingContentContainer, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(ViewHeadingContentContainer, "$this$ViewHeadingContentContainer");
            if ((i14 & 14) == 0) {
                i14 |= interfaceC3048a.mo12268t(ViewHeadingContentContainer) ? 4 : 2;
            }
            if ((i14 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-968124712, i14, -1, "com.expediagroup.egds.components.app_shell.composables.viewHeading.EGDSTeamViewHeading.<anonymous>.<anonymous> (EGDSTeamViewHeading.kt:79)");
            }
            C59783b.m186916e(ViewHeadingContentContainer, this.f237520d, this.f237521e, interfaceC3048a, i14 & 14);
            this.f237522f.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: p93.b$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f237523d;

        /* renamed from: e */
        public final /* synthetic */ String f237524e;

        /* renamed from: f */
        public final /* synthetic */ String f237525f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f237526g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC68099b f237527h;

        /* renamed from: i */
        public final /* synthetic */ EnumC27031b f237528i;

        /* renamed from: j */
        public final /* synthetic */ float f237529j;

        /* renamed from: k */
        public final /* synthetic */ Function3<C42759h, InterfaceC3048a, Integer, Unit> f237530k;

        /* renamed from: l */
        public final /* synthetic */ int f237531l;

        /* renamed from: m */
        public final /* synthetic */ int f237532m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Modifier modifier, String str, String str2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, AbstractC68099b abstractC68099b, EnumC27031b enumC27031b, float f14, Function3<? super C42759h, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f237523d = modifier;
            this.f237524e = str;
            this.f237525f = str2;
            this.f237526g = function2;
            this.f237527h = abstractC68099b;
            this.f237528i = enumC27031b;
            this.f237529j = f14;
            this.f237530k = function3;
            this.f237531l = i14;
            this.f237532m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59783b.m186913b(this.f237523d, this.f237524e, this.f237525f, this.f237526g, this.f237527h, this.f237528i, this.f237529j, this.f237530k, interfaceC3048a, C53512x1.m167679a(this.f237531l | 1), this.f237532m);
        }
    }

    /* compiled from: EGDSTeamViewHeading.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: p93.b$d */
    public static final class d extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f237533d;

        /* renamed from: e */
        public final /* synthetic */ String f237534e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC68098a f237535f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2, AbstractC68098a abstractC68098a) {
            super(3);
            this.f237533d = str;
            this.f237534e = str2;
            this.f237535f = abstractC68098a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2035o1 ViewHeadingContentContainer, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(ViewHeadingContentContainer, "$this$ViewHeadingContentContainer");
            if ((i14 & 14) == 0) {
                i14 |= interfaceC3048a.mo12268t(ViewHeadingContentContainer) ? 4 : 2;
            }
            if ((i14 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-980591202, i14, -1, "com.expediagroup.egds.components.app_shell.composables.viewHeading.EGDSTeamViewHeading.<anonymous>.<anonymous> (EGDSTeamViewHeading.kt:136)");
            }
            C59783b.m186916e(ViewHeadingContentContainer, this.f237533d, this.f237534e, interfaceC3048a, i14 & 14);
            this.f237535f.mo213738a(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: p93.b$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f237536d;

        /* renamed from: e */
        public final /* synthetic */ boolean f237537e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f237538f;

        /* renamed from: g */
        public final /* synthetic */ String f237539g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC68098a f237540h;

        /* renamed from: i */
        public final /* synthetic */ EnumC27031b f237541i;

        /* renamed from: j */
        public final /* synthetic */ float f237542j;

        /* renamed from: k */
        public final /* synthetic */ Function3<C42759h, InterfaceC3048a, Integer, Unit> f237543k;

        /* renamed from: l */
        public final /* synthetic */ int f237544l;

        /* renamed from: m */
        public final /* synthetic */ int f237545m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(String str, boolean z14, Modifier modifier, String str2, AbstractC68098a abstractC68098a, EnumC27031b enumC27031b, float f14, Function3<? super C42759h, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f237536d = str;
            this.f237537e = z14;
            this.f237538f = modifier;
            this.f237539g = str2;
            this.f237540h = abstractC68098a;
            this.f237541i = enumC27031b;
            this.f237542j = f14;
            this.f237543k = function3;
            this.f237544l = i14;
            this.f237545m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59783b.m186914c(this.f237536d, this.f237537e, this.f237538f, this.f237539g, this.f237540h, this.f237541i, this.f237542j, this.f237543k, interfaceC3048a, C53512x1.m167679a(this.f237544l | 1), this.f237545m);
        }
    }

    /* compiled from: EGDSTeamViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: p93.b$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f237546d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f237547e;

        /* renamed from: f */
        public final /* synthetic */ int f237548f;

        /* renamed from: g */
        public final /* synthetic */ int f237549g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Modifier modifier, int i14, int i15) {
            super(2);
            this.f237546d = str;
            this.f237547e = modifier;
            this.f237548f = i14;
            this.f237549g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59783b.m186915d(this.f237546d, this.f237547e, interfaceC3048a, C53512x1.m167679a(this.f237548f | 1), this.f237549g);
        }
    }

    /* compiled from: EGDSTeamViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: p93.b$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2035o1 f237550d;

        /* renamed from: e */
        public final /* synthetic */ String f237551e;

        /* renamed from: f */
        public final /* synthetic */ String f237552f;

        /* renamed from: g */
        public final /* synthetic */ int f237553g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC2035o1 interfaceC2035o1, String str, String str2, int i14) {
            super(2);
            this.f237550d = interfaceC2035o1;
            this.f237551e = str;
            this.f237552f = str2;
            this.f237553g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C59783b.m186916e(this.f237550d, this.f237551e, this.f237552f, interfaceC3048a, C53512x1.m167679a(this.f237553g | 1));
        }
    }

    /* compiled from: EGDSTeamViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: p93.b$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC68099b f237554d;

        /* renamed from: e */
        public final /* synthetic */ int f237555e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AbstractC68099b abstractC68099b, int i14) {
            super(2);
            this.f237554d = abstractC68099b;
            this.f237555e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59783b.m186917f(this.f237554d, interfaceC3048a, C53512x1.m167679a(this.f237555e | 1));
        }
    }

    /* compiled from: EGDSTeamViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: p93.b$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f237556d;

        /* renamed from: e */
        public final /* synthetic */ int f237557e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z14, int i14) {
            super(2);
            this.f237556d = z14;
            this.f237557e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59783b.m186918g(this.f237556d, interfaceC3048a, C53512x1.m167679a(this.f237557e | 1));
        }
    }

    /* compiled from: EGDSTeamViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: p93.b$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f237558d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f237559e;

        /* renamed from: f */
        public final /* synthetic */ int f237560f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(float f14, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14) {
            super(2);
            this.f237558d = f14;
            this.f237559e = function3;
            this.f237560f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59783b.m186919h(this.f237558d, this.f237559e, interfaceC3048a, C53512x1.m167679a(this.f237560f | 1));
        }
    }

    /* renamed from: a */
    public static final void m186912a(Function3<? super C42759h, ? super InterfaceC3048a, ? super Integer, Unit> function3, float f14, float f15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-571689142);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function3) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-571689142, i15, -1, "com.expediagroup.egds.components.app_shell.composables.viewHeading.AdditionalContent (EGDSTeamViewHeading.kt:192)");
            }
            if (function3 != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C2049t1.m7612a(C2043r1.m7574i(companion, f14), interfaceC3048aMo12172C, 0);
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "EGDSTeamViewHeadingAdditionalContent");
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2024l c2024l = C2024l.f10204a;
                function3.invoke(C42759h.m134760k(f15), interfaceC3048aMo12172C, Integer.valueOf(((i15 << 3) & 112) | ((i15 >> 6) & 14)));
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(function3, f14, f15, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011c  */
    @kotlin.Deprecated
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m186913b(androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull java.lang.String r21, java.lang.String r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r23, s93.AbstractC68099b r24, fd3.EnumC27031b r25, float r26, kotlin.jvm.functions.Function3<? super p396l2.C42759h, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p93.C59783b.m186913b(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, kotlin.jvm.functions.Function2, s93.b, fd3.b, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x012f A[PHI: r5 r6 r7 r8 r12 r14
  0x012f: PHI (r5v11 float) = (r5v8 float), (r5v13 float) binds: [B:119:0x0158, B:103:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012f: PHI (r6v13 androidx.compose.ui.Modifier) = (r6v3 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier) binds: [B:119:0x0158, B:103:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012f: PHI (r7v15 int) = (r7v5 int), (r7v17 int) binds: [B:119:0x0158, B:103:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012f: PHI (r8v7 java.lang.String) = (r8v3 java.lang.String), (r8v2 java.lang.String) binds: [B:119:0x0158, B:103:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012f: PHI (r12v7 s93.a) = (r12v4 s93.a), (r12v3 s93.a) binds: [B:119:0x0158, B:103:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012f: PHI (r14v7 fd3.b) = (r14v4 fd3.b), (r14v3 fd3.b) binds: [B:119:0x0158, B:103:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0112  */
    @kotlin.Deprecated
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m186914c(@org.jetbrains.annotations.NotNull java.lang.String r20, boolean r21, androidx.compose.p019ui.Modifier r22, java.lang.String r23, s93.AbstractC68098a r24, fd3.EnumC27031b r25, float r26, kotlin.jvm.functions.Function3<? super p396l2.C42759h, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p93.C59783b.m186914c(java.lang.String, boolean, androidx.compose.ui.Modifier, java.lang.String, s93.a, fd3.b, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m186915d(@org.jetbrains.annotations.NotNull java.lang.String r19, androidx.compose.p019ui.Modifier r20, androidx.compose.runtime.InterfaceC3048a r21, int r22, int r23) {
        /*
            r0 = r19
            r9 = r22
            r10 = r23
            java.lang.String r1 = "subheading"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r1 = 366415627(0x15d70f0b, float:8.686154E-26)
            r2 = r21
            androidx.compose.runtime.a r6 = r2.mo12172C(r1)
            r2 = r10 & 1
            if (r2 == 0) goto L1b
            r2 = r9 | 6
            goto L2b
        L1b:
            r2 = r9 & 14
            if (r2 != 0) goto L2a
            boolean r2 = r6.mo12268t(r0)
            if (r2 == 0) goto L27
            r2 = 4
            goto L28
        L27:
            r2 = 2
        L28:
            r2 = r2 | r9
            goto L2b
        L2a:
            r2 = r9
        L2b:
            r3 = r10 & 2
            if (r3 == 0) goto L34
            r2 = r2 | 48
        L31:
            r4 = r20
            goto L46
        L34:
            r4 = r9 & 112(0x70, float:1.57E-43)
            if (r4 != 0) goto L31
            r4 = r20
            boolean r5 = r6.mo12268t(r4)
            if (r5 == 0) goto L43
            r5 = 32
            goto L45
        L43:
            r5 = 16
        L45:
            r2 = r2 | r5
        L46:
            r5 = r2 & 91
            r7 = 18
            if (r5 != r7) goto L58
            boolean r5 = r6.mo12229d()
            if (r5 != 0) goto L53
            goto L58
        L53:
            r6.mo12256p()
            r11 = r4
            goto L9a
        L58:
            if (r3 == 0) goto L5e
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.p019ui.Modifier.INSTANCE
            r11 = r3
            goto L5f
        L5e:
            r11 = r4
        L5f:
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L6b
            r3 = -1
            java.lang.String r4 = "com.expediagroup.egds.components.app_shell.composables.viewHeading.EGDSTeamViewHeadingSubText (EGDSTeamViewHeading.kt:155)"
            androidx.compose.runtime.C3049b.m12472S(r1, r2, r3, r4)
        L6b:
            java.lang.String r1 = "EGDSTeamViewHeadingSubheading"
            androidx.compose.ui.Modifier r1 = androidx.compose.p019ui.platform.C3519q2.m15206a(r11, r1)
            md3.a$c r12 = new md3.a$c
            r17 = 15
            r18 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r2 = r2 & 14
            int r3 = md3.AbstractC52073a.c.f208127f
            int r3 = r3 << 3
            r7 = r2 | r3
            r8 = 56
            r3 = 0
            r4 = 0
            r5 = 0
            r2 = r1
            r1 = r12
            com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L9a
            androidx.compose.runtime.C3049b.m12471R()
        L9a:
            n0.i2 r1 = r6.mo12181F()
            if (r1 == 0) goto La8
            p93.b$f r2 = new p93.b$f
            r2.<init>(r0, r11, r9, r10)
            r1.mo12535a(r2)
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p93.C59783b.m186915d(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final void m186916e(InterfaceC2035o1 interfaceC2035o1, String str, String str2, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC2035o1 interfaceC2035o12;
        String str3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1077696342);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2035o1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC2035o12 = interfaceC2035o1;
            str3 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1077696342, i16, -1, "com.expediagroup.egds.components.app_shell.composables.viewHeading.HeadingContent (EGDSTeamViewHeading.kt:219)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(interfaceC2035o1, companion, 1.0f, false, 2, null);
            interfaceC2035o12 = interfaceC2035o1;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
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
            str3 = str;
            C18400a1.m45686b(str3, AbstractC52077e.f.f208203b, C3519q2.m15206a(companion, "EGDSTeamViewHeadingHeading"), null, true, null, null, 0, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 24960 | (AbstractC52077e.f.f208212k << 3), 232);
            interfaceC3048aMo12172C.mo12271u(-1178271963);
            if (str2 != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion, C62138a.m193565a(interfaceC3048aMo12172C, 0)), interfaceC3048aMo12172C, 0);
                m186915d(str2, null, interfaceC3048aMo12172C, 0, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(interfaceC2035o12, str3, str2, i14));
        }
    }

    /* renamed from: f */
    public static final void m186917f(AbstractC68099b abstractC68099b, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1587611569);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC68099b) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1587611569, i15, -1, "com.expediagroup.egds.components.app_shell.composables.viewHeading.ToolbarPadding (EGDSTeamViewHeading.kt:176)");
            }
            if (!Intrinsics.m123810e(abstractC68099b, AbstractC68099b.a.f272391a)) {
                C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7574i(Modifier.INSTANCE, abstractC68099b.mo213749a(interfaceC3048aMo12172C, i15 & 14)), 0.0f, 1, null), "EGDSTeamViewHeadingTopPadding"), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(abstractC68099b, i14));
        }
    }

    /* renamed from: g */
    public static final void m186918g(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-332333254);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-332333254, i15, -1, "com.expediagroup.egds.components.app_shell.composables.viewHeading.TopBarPadding (EGDSTeamViewHeading.kt:164)");
            }
            if (z14) {
                C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48501x5(interfaceC3048aMo12172C, C18518c.f60318b)), 0.0f, 1, null), "EGDSTeamViewHeadingTopPadding"), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(z14, i14));
        }
    }

    /* renamed from: h */
    public static final void m186919h(float f14, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1978910209);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1978910209, i15, -1, "com.expediagroup.egds.components.app_shell.composables.viewHeading.ViewHeadingContentContainer (EGDSTeamViewHeading.kt:206)");
            }
            InterfaceC3070c.c cVarM12809l = InterfaceC3070c.INSTANCE.m12809l();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C62138a.m193567c(interfaceC3048aMo12172C, 0));
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, f14, 0.0f, 2, null);
            int i16 = ((i15 << 6) & 7168) | 384;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12809l, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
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
            interfaceC53450i2Mo12181F.mo12535a(new j(f14, function3, i14));
        }
    }
}
