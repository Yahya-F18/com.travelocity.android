package kotlin;

import android.annotation.SuppressLint;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18447o0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57260b;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import sb3.EnumC68191p;
import sb3.IconData;
import sb3.Option;

/* compiled from: EGDSSelectInput.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001a·\u0001\u0010\u0019\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aÁ\u0001\u0010\u001c\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u001b\u001a\u00020\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"", "Lsb3/t;", UrlParamsAndKeys.optionsParam, "selectedOption", "Lkotlin/Function1;", "", "onClick", "Ln0/i1;", "", "expanded", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "expandStateUpdate", "", PillElement.JSON_PROPERTY_LABEL, "placeholder", "Lsb3/s;", "leadingIcon", "required", "errorMessage", "readOnly", "enabled", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "b", "(Ljava/util/List;Lsb3/t;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Lsb3/s;ZLjava/lang/String;ZZLandroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/runtime/a;III)V", "dropdownModifier", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Lsb3/t;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Lsb3/s;ZLjava/lang/String;ZZLandroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/runtime/a;III)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ua3.a */
/* loaded from: classes7.dex */
public final class C75354a {

    /* compiled from: EGDSSelectInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.a$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final a f304392d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: EGDSSelectInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Option> f304393d;

        /* renamed from: e */
        public final /* synthetic */ Option f304394e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Option, Unit> f304395f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f304396g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f304397h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f304398i;

        /* renamed from: j */
        public final /* synthetic */ String f304399j;

        /* renamed from: k */
        public final /* synthetic */ String f304400k;

        /* renamed from: l */
        public final /* synthetic */ IconData f304401l;

        /* renamed from: m */
        public final /* synthetic */ boolean f304402m;

        /* renamed from: n */
        public final /* synthetic */ String f304403n;

        /* renamed from: o */
        public final /* synthetic */ boolean f304404o;

        /* renamed from: p */
        public final /* synthetic */ boolean f304405p;

        /* renamed from: q */
        public final /* synthetic */ LazyListState f304406q;

        /* renamed from: r */
        public final /* synthetic */ int f304407r;

        /* renamed from: s */
        public final /* synthetic */ int f304408s;

        /* renamed from: t */
        public final /* synthetic */ int f304409t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<Option> list, Option option, Function1<? super Option, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, Modifier modifier, Function0<Unit> function0, String str, String str2, IconData iconData, boolean z14, String str3, boolean z15, boolean z16, LazyListState lazyListState, int i14, int i15, int i16) {
            super(2);
            this.f304393d = list;
            this.f304394e = option;
            this.f304395f = function1;
            this.f304396g = interfaceC53449i1;
            this.f304397h = modifier;
            this.f304398i = function0;
            this.f304399j = str;
            this.f304400k = str2;
            this.f304401l = iconData;
            this.f304402m = z14;
            this.f304403n = str3;
            this.f304404o = z15;
            this.f304405p = z16;
            this.f304406q = lazyListState;
            this.f304407r = i14;
            this.f304408s = i15;
            this.f304409t = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75354a.m236218b(this.f304393d, this.f304394e, this.f304395f, this.f304396g, this.f304397h, this.f304398i, this.f304399j, this.f304400k, this.f304401l, this.f304402m, this.f304403n, this.f304404o, this.f304405p, this.f304406q, interfaceC3048a, C53512x1.m167679a(this.f304407r | 1), C53512x1.m167679a(this.f304408s), this.f304409t);
        }
    }

    /* compiled from: EGDSSelectInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.a$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final c f304410d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: EGDSSelectInput.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lsb3/t;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsb3/t;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.a$d */
    public static final class d extends Lambda implements Function1<Option, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Option, Unit> f304411d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super Option, Unit> function1) {
            super(1);
            this.f304411d = function1;
        }

        /* renamed from: a */
        public final void m236221a(@NotNull Option it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f304411d.invoke(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Option option) {
            m236221a(option);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSelectInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.a$e */
    public static final class e extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f304412d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f304413e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0<Unit> function0, Function0<Unit> function02) {
            super(0);
            this.f304412d = function0;
            this.f304413e = function02;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f304412d.invoke();
            this.f304413e.invoke();
        }
    }

    /* compiled from: EGDSSelectInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.a$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final f f304414d = new f();

        public f() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSelectInput.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.a$g */
    public static final class g extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final g f304415d = new g();

        public g() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSelectInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.a$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Option> f304416d;

        /* renamed from: e */
        public final /* synthetic */ Option f304417e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Option, Unit> f304418f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f304419g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f304420h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f304421i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f304422j;

        /* renamed from: k */
        public final /* synthetic */ String f304423k;

        /* renamed from: l */
        public final /* synthetic */ String f304424l;

        /* renamed from: m */
        public final /* synthetic */ IconData f304425m;

        /* renamed from: n */
        public final /* synthetic */ boolean f304426n;

        /* renamed from: o */
        public final /* synthetic */ String f304427o;

        /* renamed from: p */
        public final /* synthetic */ boolean f304428p;

        /* renamed from: q */
        public final /* synthetic */ boolean f304429q;

        /* renamed from: r */
        public final /* synthetic */ LazyListState f304430r;

        /* renamed from: s */
        public final /* synthetic */ int f304431s;

        /* renamed from: t */
        public final /* synthetic */ int f304432t;

        /* renamed from: u */
        public final /* synthetic */ int f304433u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(List<Option> list, Option option, Function1<? super Option, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, Modifier modifier, Modifier modifier2, Function0<Unit> function0, String str, String str2, IconData iconData, boolean z14, String str3, boolean z15, boolean z16, LazyListState lazyListState, int i14, int i15, int i16) {
            super(2);
            this.f304416d = list;
            this.f304417e = option;
            this.f304418f = function1;
            this.f304419g = interfaceC53449i1;
            this.f304420h = modifier;
            this.f304421i = modifier2;
            this.f304422j = function0;
            this.f304423k = str;
            this.f304424l = str2;
            this.f304425m = iconData;
            this.f304426n = z14;
            this.f304427o = str3;
            this.f304428p = z15;
            this.f304429q = z16;
            this.f304430r = lazyListState;
            this.f304431s = i14;
            this.f304432t = i15;
            this.f304433u = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75354a.m236217a(this.f304416d, this.f304417e, this.f304418f, this.f304419g, this.f304420h, this.f304421i, this.f304422j, this.f304423k, this.f304424l, this.f304425m, this.f304426n, this.f304427o, this.f304428p, this.f304429q, this.f304430r, interfaceC3048a, C53512x1.m167679a(this.f304431s | 1), C53512x1.m167679a(this.f304432t), this.f304433u);
        }
    }

    /* compiled from: EGDSSelectInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.a$i */
    public static final class i extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f304434d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(0);
            this.f304434d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f304434d.setValue(Boolean.valueOf(!r1.getValue().booleanValue()));
        }
    }

    /* compiled from: EGDSSelectInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.a$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f304435d;

        /* renamed from: e */
        public final /* synthetic */ String f304436e;

        /* renamed from: f */
        public final /* synthetic */ int f304437f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Modifier modifier, String str, int i14) {
            super(2);
            this.f304435d = modifier;
            this.f304436e = str;
            this.f304437f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75354a.m236219c(this.f304435d, this.f304436e, interfaceC3048a, C53512x1.m167679a(this.f304437f | 1));
        }
    }

    /* renamed from: a */
    public static final void m236217a(@NotNull List<Option> options, Option option, @NotNull Function1<? super Option, Unit> onClick, @NotNull InterfaceC53449i1<Boolean> expanded, Modifier modifier, Modifier modifier2, Function0<Unit> function0, String str, String str2, IconData iconData, boolean z14, String str3, boolean z15, boolean z16, LazyListState lazyListState, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        LazyListState lazyListStateM7737c;
        int i17;
        boolean z17;
        Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        int i18;
        int i19;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(expanded, "expanded");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1842672588);
        Modifier modifier4 = (i16 & 16) != 0 ? Modifier.INSTANCE : modifier;
        Modifier modifier5 = (i16 & 32) != 0 ? Modifier.INSTANCE : modifier2;
        Function0<Unit> function02 = (i16 & 64) != 0 ? c.f304410d : function0;
        String str4 = (i16 & 128) != 0 ? "" : str;
        String str5 = (i16 & 256) != 0 ? null : str2;
        IconData iconData2 = (i16 & 512) != 0 ? null : iconData;
        String str6 = str4;
        boolean z18 = (i16 & 1024) != 0 ? false : z14;
        String str7 = (i16 & 2048) != 0 ? "" : str3;
        boolean z19 = (i16 & 4096) != 0 ? false : z15;
        boolean z24 = (i16 & Segment.SIZE) != 0 ? true : z16;
        if ((i16 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
            lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            i17 = i15 & (-57345);
        } else {
            lazyListStateM7737c = lazyListState;
            i17 = i15;
        }
        if (C3049b.m12463J()) {
            z17 = z19;
            C3049b.m12472S(-1842672588, i14, i17, "com.expediagroup.egds.components.core.composables.input.EGDSSelectInput (EGDSSelectInput.kt:128)");
        } else {
            z17 = z19;
        }
        String label = option != null ? option.getLabel() : null;
        String str8 = label != null ? label : "";
        interfaceC3048aMo12172C.mo12271u(121439388);
        boolean z25 = (((i14 & 7168) ^ 3072) > 2048 && interfaceC3048aMo12172C.mo12268t(expanded)) || (i14 & 3072) == 2048;
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (z25 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new i(expanded);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        Function0 function03 = (Function0) objMo12199O;
        interfaceC3048aMo12172C.mo12262r();
        int i24 = i17;
        Modifier modifier6 = modifier5;
        Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
        Modifier modifierM15206a = C3519q2.m15206a(modifier4, "EGDSSelectInput");
        C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
        InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
        Modifier modifier7 = modifier4;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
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
        LazyListState lazyListState2 = lazyListStateM7737c;
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2044s c2044s = C2044s.f10280a;
        interfaceC3048aMo12172C.mo12271u(1969989808);
        if (z24) {
            interfaceC3048aMo12172C.mo12271u(1969992613);
            boolean z26 = (((i14 & 896) ^ 384) > 256 && interfaceC3048aMo12172C.mo12268t(onClick)) || (i14 & 384) == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z26 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new d(onClick);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1969996692);
            i19 = 29360128;
            i18 = 458752;
            boolean zMo12268t = ((((i14 & 3670016) ^ 1572864) > 1048576 && interfaceC3048aMo12172C.mo12268t(function02)) || (i14 & 1572864) == 1048576) | interfaceC3048aMo12172C.mo12268t(function03);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new e(function03, function02);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18447o0.m46186a(options, function1, expanded, (Function0) objMo12199O3, null, modifier6, option, lazyListState2, interfaceC3048aMo12172C, ((i14 >> 3) & 896) | 8 | (i14 & 458752) | ((i14 << 15) & 3670016) | ((i24 << 9) & 29360128), 16);
            modifier3 = modifier6;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            modifier3 = modifier6;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            i18 = 458752;
            i19 = 29360128;
        }
        interfaceC3048a2.mo12262r();
        Modifier modifierM241497e = C77028m.m241497e(modifierM7573h, true, f.f304414d);
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
        int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM241497e);
        Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
        }
        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
        C2024l c2024l = C2024l.f10204a;
        String str9 = str5;
        Function0<Unit> function04 = function02;
        String str10 = str7;
        boolean z27 = z24;
        boolean z28 = z17;
        String str11 = str8;
        IconData iconData3 = iconData2;
        boolean z29 = z18;
        InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
        boolean z34 = true;
        C75356c.m236275a(str6, modifierM7573h, EnumC68191p.f272824l, str11, str9, str10, null, iconData3, null, z27, z29, z28, 0, null, null, null, (z17 || !z24) ? null : function03, C71330i.m223057b(C18376R.string.accessibility_select_input_on_click_label, interfaceC3048a2, 0), g.f304415d, interfaceC3048a3, ((i14 >> 21) & 14) | 432 | ((i14 >> 12) & 57344) | ((i24 << 12) & i18) | ((i14 >> 6) & i19) | ((i24 << 18) & 1879048192), (i24 & 14) | 100663296 | ((i24 >> 3) & 112), 61760);
        if (!expanded.getValue().booleanValue() || !z27) {
            z34 = false;
        }
        interfaceC3048a3.mo12271u(-1943034503);
        if (z34) {
            m236219c(modifierM7573h, str10, interfaceC3048a3, (i24 & 112) | 6);
        }
        interfaceC3048a3.mo12262r();
        interfaceC3048a3.mo12244l();
        interfaceC3048a3.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(options, option, onClick, expanded, modifier7, modifier3, function04, str6, str9, iconData3, z29, str10, z28, z27, lazyListState2, i14, i15, i16));
        }
    }

    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: b */
    public static final void m236218b(@NotNull List<Option> options, Option option, @NotNull Function1<? super Option, Unit> onClick, @NotNull InterfaceC53449i1<Boolean> expanded, Modifier modifier, Function0<Unit> function0, String str, String str2, IconData iconData, boolean z14, String str3, boolean z15, boolean z16, LazyListState lazyListState, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        int i17;
        LazyListState lazyListStateM7737c;
        int i18;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(expanded, "expanded");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-602638255);
        Modifier modifier2 = (i16 & 16) != 0 ? Modifier.INSTANCE : modifier;
        Function0<Unit> function02 = (i16 & 32) != 0 ? a.f304392d : function0;
        String str4 = (i16 & 64) != 0 ? "" : str;
        String str5 = (i16 & 128) != 0 ? null : str2;
        IconData iconData2 = (i16 & 256) != 0 ? null : iconData;
        boolean z17 = (i16 & 512) != 0 ? false : z14;
        String str6 = (i16 & 1024) != 0 ? "" : str3;
        boolean z18 = (i16 & 2048) != 0 ? false : z15;
        boolean z19 = (i16 & 4096) != 0 ? true : z16;
        if ((i16 & Segment.SIZE) != 0) {
            i17 = i15;
            i18 = i17 & (-7169);
            lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
        } else {
            i17 = i15;
            lazyListStateM7737c = lazyListState;
            i18 = i17;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-602638255, i14, i18, "com.expediagroup.egds.components.core.composables.input.EGDSSelectInput (EGDSSelectInput.kt:70)");
        }
        int i19 = i14 << 3;
        int i24 = i18 << 3;
        m236217a(options, option, onClick, expanded, modifier2, Modifier.INSTANCE, function02, str4, str5, iconData2, z17, str6, z18, z19, lazyListStateM7737c, interfaceC3048aMo12172C, (i14 & 112) | 196616 | (i14 & 896) | (i14 & 7168) | (i14 & 57344) | (3670016 & i19) | (29360128 & i19) | (234881024 & i19) | (i19 & 1879048192), ((i14 >> 27) & 14) | (i24 & 112) | (i24 & 896) | (i24 & 7168) | (57344 & i24), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(options, option, onClick, expanded, modifier2, function02, str4, str5, iconData2, z17, str6, z18, z19, lazyListStateM7737c, i14, i17, i16));
        }
    }

    /* renamed from: c */
    public static final void m236219c(Modifier modifier, String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1968193847);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1968193847, i15, -1, "com.expediagroup.egds.components.core.composables.input.InputFocusBorder (EGDSSelectInput.kt:177)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            BoxKt.m7200a(C3519q2.m15206a(BorderKt.m6643e(C2043r1.m7574i(modifier, C42759h.m134762p(c18518c.m48426o2(interfaceC3048aMo12172C, i16) * C57260b.m178530c(interfaceC3048aMo12172C, 0))), C1962k.m7183a(C75359f.m236360h(true, str.length() > 0, interfaceC3048aMo12172C, 6), C75358e.f305075a.m236347j(true, str.length() > 0, interfaceC3048aMo12172C, 390)), C2329e.m8720d(c18518c.m48378i2(interfaceC3048aMo12172C, i16))), "selectFocusedBorder"), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(modifier, str, i14));
        }
    }
}
