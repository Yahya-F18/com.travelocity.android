package p667v9;

import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C33721b0;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41070m;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p636u9.C75082d;
import p636u9.EnumC75085g;
import p636u9.ShowkaseBrowserColor;
import p636u9.ShowkaseBrowserComponent;
import p636u9.ShowkaseBrowserScreenMetadata;
import p636u9.ShowkaseBrowserTypography;
import p658v0.C76975c;

/* compiled from: ShowkaseGroupsScreen.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aK\u0010\f\u001a\u00020\n2\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0010\u001a\u00020\u000f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aO\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0000\"\u0004\b\u0000\u0010\u00122\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a?\u0010\u0018\u001a\u00020\n2\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a?\u0010\u001c\u001a\u00020\n2\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u001c\u0010\u0019\u001a?\u0010\u001e\u001a\u00020\n2\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u001e\u0010\u0019¨\u0006\u001f"}, m122960d2 = {"", "", "", "groupedTypographyMap", "Ln0/i1;", "Lu9/c;", "showkaseBrowserScreenMetadata", "Li7/b0;", "navController", "Lkotlin/Function0;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Map;Ln0/i1;Li7/b0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "list", "", PhoneLaunchActivity.TAG, "(Ljava/util/List;)I", "T", "map", "e", "(Ljava/util/Map;Ln0/i1;)Ljava/util/Map;", "Lu9/b;", "groupedComponentMap", "b", "(Ljava/util/Map;Ln0/i1;Li7/b0;Landroidx/compose/runtime/a;I)V", "Lu9/a;", "groupedColorsMap", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lu9/e;", "d", "showkase_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v9.q */
/* loaded from: classes12.dex */
public final class C77433q {

    /* compiled from: ShowkaseGroupsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.q$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f314848d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C33721b0 c33721b0) {
            super(0);
            this.f314848d = c33721b0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C77424h.m242909w(this.f314848d, EnumC75085g.COLORS_IN_A_GROUP);
        }
    }

    /* compiled from: ShowkaseGroupsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.q$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserColor>> f314849d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314850e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314851f;

        /* renamed from: g */
        public final /* synthetic */ int f314852g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Map<String, ? extends List<ShowkaseBrowserColor>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, int i14) {
            super(2);
            this.f314849d = map;
            this.f314850e = interfaceC53449i1;
            this.f314851f = c33721b0;
            this.f314852g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77433q.m242977a(this.f314849d, this.f314850e, this.f314851f, interfaceC3048a, C53512x1.m167679a(this.f314852g | 1));
        }
    }

    /* compiled from: ShowkaseGroupsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.q$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f314853d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C33721b0 c33721b0) {
            super(0);
            this.f314853d = c33721b0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C77424h.m242909w(this.f314853d, EnumC75085g.COMPONENTS_IN_A_GROUP);
        }
    }

    /* compiled from: ShowkaseGroupsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.q$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314854d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314855e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314856f;

        /* renamed from: g */
        public final /* synthetic */ int f314857g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Map<String, ? extends List<ShowkaseBrowserComponent>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, int i14) {
            super(2);
            this.f314854d = map;
            this.f314855e = interfaceC53449i1;
            this.f314856f = c33721b0;
            this.f314857g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77433q.m242978b(this.f314854d, this.f314855e, this.f314856f, interfaceC3048a, C53512x1.m167679a(this.f314857g | 1));
        }
    }

    /* compiled from: ShowkaseGroupsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v9.q$e */
    public static final class e extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<Object>> f314858d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314859e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f314860f;

        /* renamed from: g */
        public final /* synthetic */ int f314861g;

        /* compiled from: ShowkaseGroupsScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: v9.q$e$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314862d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f314863e;

            /* renamed from: f */
            public final /* synthetic */ String f314864f;

            /* compiled from: ShowkaseGroupsScreen.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: v9.q$e$a$a, reason: collision with other inner class name */
            public static final class C90229a extends Lambda implements Function1<ShowkaseBrowserScreenMetadata, ShowkaseBrowserScreenMetadata> {

                /* renamed from: d */
                public final /* synthetic */ String f314865d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90229a(String str) {
                    super(1);
                    this.f314865d = str;
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ShowkaseBrowserScreenMetadata invoke(@NotNull ShowkaseBrowserScreenMetadata update) {
                    Intrinsics.checkNotNullParameter(update, "$this$update");
                    return ShowkaseBrowserScreenMetadata.m235351b(update, this.f314865d, null, null, null, false, null, 14, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, Function0<Unit> function0, String str) {
                super(0);
                this.f314862d = interfaceC53449i1;
                this.f314863e = function0;
                this.f314864f = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C75082d.m235362d(this.f314862d, new C90229a(this.f314864f));
                this.f314863e.invoke();
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.q$e$b */
        public static final class b extends Lambda implements Function1 {

            /* renamed from: d */
            public static final b f314866d = new b();

            public b() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((Map.Entry<? extends String, ? extends List<? extends Object>>) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(Map.Entry<? extends String, ? extends List<? extends Object>> entry) {
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.q$e$c */
        public static final class c extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ Function1 f314867d;

            /* renamed from: e */
            public final /* synthetic */ List f314868e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Function1 function1, List list) {
                super(1);
                this.f314867d = function1;
                this.f314868e = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                return this.f314867d.invoke(this.f314868e.get(i14));
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.q$e$d */
        public static final class d extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f314869d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1 f314870e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f314871f;

            /* renamed from: g */
            public final /* synthetic */ int f314872g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(List list, InterfaceC53449i1 interfaceC53449i1, Function0 function0, int i14) {
                super(4);
                this.f314869d = list;
                this.f314870e = interfaceC53449i1;
                this.f314871f = function0;
                this.f314872g = i14;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i15 & 14) == 0) {
                    i16 = (interfaceC3048a.mo12268t(items) ? 4 : 2) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 112) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 731) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:144)");
                }
                Map.Entry entry = (Map.Entry) this.f314869d.get(i14);
                String str = (String) entry.getKey();
                String str2 = str + " (" + C77433q.m242982f((List) entry.getValue()) + ")";
                interfaceC3048a.mo12197N(1618982084);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f314870e) | interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12268t(this.f314871f);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(this.f314870e, this.f314871f, str);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12221Z();
                C77419c.m242873c(str2, (Function0) objMo12199O, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Map<String, ? extends List<? extends Object>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, Function0<Unit> function0, int i14) {
            super(1);
            this.f314858d = map;
            this.f314859e = interfaceC53449i1;
            this.f314860f = function0;
            this.f314861g = i14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            List listQ1 = CollectionsKt.m123352q1(this.f314858d.entrySet());
            InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1 = this.f314859e;
            Function0<Unit> function0 = this.f314860f;
            int i14 = this.f314861g;
            LazyColumn.mo7967j(listQ1.size(), null, new c(b.f314866d, listQ1), C76975c.m241306c(-632812321, true, new d(listQ1, interfaceC53449i1, function0, i14)));
        }
    }

    /* compiled from: ShowkaseGroupsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.q$f */
    public static final class f extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314873d;

        /* renamed from: e */
        public final /* synthetic */ C33721b0 f314874e;

        /* renamed from: f */
        public final /* synthetic */ AppCompatActivity f314875f;

        /* compiled from: ShowkaseGroupsScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: v9.q$f$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ AppCompatActivity f314876d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppCompatActivity appCompatActivity) {
                super(0);
                this.f314876d = appCompatActivity;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f314876d.finish();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, AppCompatActivity appCompatActivity) {
            super(0);
            this.f314873d = interfaceC53449i1;
            this.f314874e = c33721b0;
            this.f314875f = appCompatActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C77425i.m242929d(this.f314873d, this.f314874e, new a(this.f314875f));
        }
    }

    /* compiled from: ShowkaseGroupsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.q$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<?>> f314877d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314878e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314879f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f314880g;

        /* renamed from: h */
        public final /* synthetic */ int f314881h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Map<String, ? extends List<?>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, Function0<Unit> function0, int i14) {
            super(2);
            this.f314877d = map;
            this.f314878e = interfaceC53449i1;
            this.f314879f = c33721b0;
            this.f314880g = function0;
            this.f314881h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77433q.m242979c(this.f314877d, this.f314878e, this.f314879f, this.f314880g, interfaceC3048a, C53512x1.m167679a(this.f314881h | 1));
        }
    }

    /* compiled from: ShowkaseGroupsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.q$h */
    public static final class h extends Lambda implements Function1<ShowkaseBrowserScreenMetadata, ShowkaseBrowserScreenMetadata> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserTypography>> f314882d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Map<String, ? extends List<ShowkaseBrowserTypography>> map) {
            super(1);
            this.f314882d = map;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ShowkaseBrowserScreenMetadata invoke(@NotNull ShowkaseBrowserScreenMetadata update) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            return ShowkaseBrowserScreenMetadata.m235351b(update, (String) ((Map.Entry) CollectionsKt.m123359u0(this.f314882d.entrySet())).getKey(), null, null, null, false, null, 62, null);
        }
    }

    /* compiled from: ShowkaseGroupsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.q$i */
    public static final class i extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f314883d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C33721b0 c33721b0) {
            super(0);
            this.f314883d = c33721b0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C77424h.m242909w(this.f314883d, EnumC75085g.TYPOGRAPHY_IN_A_GROUP);
        }
    }

    /* compiled from: ShowkaseGroupsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.q$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserTypography>> f314884d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314885e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314886f;

        /* renamed from: g */
        public final /* synthetic */ int f314887g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Map<String, ? extends List<ShowkaseBrowserTypography>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, int i14) {
            super(2);
            this.f314884d = map;
            this.f314885e = interfaceC53449i1;
            this.f314886f = c33721b0;
            this.f314887g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77433q.m242980d(this.f314884d, this.f314885e, this.f314886f, interfaceC3048a, C53512x1.m167679a(this.f314887g | 1));
        }
    }

    /* renamed from: a */
    public static final void m242977a(@NotNull Map<String, ? extends List<ShowkaseBrowserColor>> groupedColorsMap, @NotNull InterfaceC53449i1<ShowkaseBrowserScreenMetadata> showkaseBrowserScreenMetadata, @NotNull C33721b0 navController, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(groupedColorsMap, "groupedColorsMap");
        Intrinsics.checkNotNullParameter(showkaseBrowserScreenMetadata, "showkaseBrowserScreenMetadata");
        Intrinsics.checkNotNullParameter(navController, "navController");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1542709814);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1542709814, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseColorGroupsScreen (ShowkaseGroupsScreen.kt:96)");
        }
        m242979c(groupedColorsMap, showkaseBrowserScreenMetadata, navController, new a(navController), interfaceC3048aMo12172C, (i14 & 112) | 520);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new b(groupedColorsMap, showkaseBrowserScreenMetadata, navController, i14));
    }

    /* renamed from: b */
    public static final void m242978b(@NotNull Map<String, ? extends List<ShowkaseBrowserComponent>> groupedComponentMap, @NotNull InterfaceC53449i1<ShowkaseBrowserScreenMetadata> showkaseBrowserScreenMetadata, @NotNull C33721b0 navController, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(groupedComponentMap, "groupedComponentMap");
        Intrinsics.checkNotNullParameter(showkaseBrowserScreenMetadata, "showkaseBrowserScreenMetadata");
        Intrinsics.checkNotNullParameter(navController, "navController");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-220559280);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-220559280, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseComponentGroupsScreen (ShowkaseGroupsScreen.kt:81)");
        }
        m242979c(groupedComponentMap, showkaseBrowserScreenMetadata, navController, new c(navController), interfaceC3048aMo12172C, (i14 & 112) | 520);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new d(groupedComponentMap, showkaseBrowserScreenMetadata, navController, i14));
    }

    /* renamed from: c */
    public static final void m242979c(@NotNull Map<String, ? extends List<?>> groupedTypographyMap, @NotNull InterfaceC53449i1<ShowkaseBrowserScreenMetadata> showkaseBrowserScreenMetadata, @NotNull C33721b0 navController, @NotNull Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(groupedTypographyMap, "groupedTypographyMap");
        Intrinsics.checkNotNullParameter(showkaseBrowserScreenMetadata, "showkaseBrowserScreenMetadata");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(177457901);
        if (C3049b.m12463J()) {
            C3049b.m12472S(177457901, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseGroupsScreen (ShowkaseGroupsScreen.kt:17)");
        }
        C2080b.m7739a(null, null, null, false, null, null, null, false, new e(m242981e(C41076s.m123586h(groupedTypographyMap), showkaseBrowserScreenMetadata), showkaseBrowserScreenMetadata, onClick, i14), interfaceC3048aMo12172C, 0, SuggestionResultType.REGION);
        Object objMo12231e = interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        Intrinsics.m123813h(objMo12231e, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        C77417a.m242866a(new f(showkaseBrowserScreenMetadata, navController, (AppCompatActivity) objMo12231e), interfaceC3048aMo12172C, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new g(groupedTypographyMap, showkaseBrowserScreenMetadata, navController, onClick, i14));
    }

    /* renamed from: d */
    public static final void m242980d(@NotNull Map<String, ? extends List<ShowkaseBrowserTypography>> groupedTypographyMap, @NotNull InterfaceC53449i1<ShowkaseBrowserScreenMetadata> showkaseBrowserScreenMetadata, @NotNull C33721b0 navController, InterfaceC3048a interfaceC3048a, int i14) {
        Map<String, ? extends List<ShowkaseBrowserTypography>> map;
        InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1;
        C33721b0 c33721b0;
        Intrinsics.checkNotNullParameter(groupedTypographyMap, "groupedTypographyMap");
        Intrinsics.checkNotNullParameter(showkaseBrowserScreenMetadata, "showkaseBrowserScreenMetadata");
        Intrinsics.checkNotNullParameter(navController, "navController");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(946867784);
        if (C3049b.m12463J()) {
            C3049b.m12472S(946867784, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseTypographyGroupsScreen (ShowkaseGroupsScreen.kt:111)");
        }
        if (groupedTypographyMap.size() == 1) {
            interfaceC3048aMo12172C.mo12197N(-1768702417);
            C75082d.m235362d(showkaseBrowserScreenMetadata, new h(groupedTypographyMap));
            C77434r.m242985a(groupedTypographyMap, showkaseBrowserScreenMetadata, navController, interfaceC3048aMo12172C, (i14 & 112) | 520);
            interfaceC3048aMo12172C.mo12221Z();
            map = groupedTypographyMap;
            interfaceC53449i1 = showkaseBrowserScreenMetadata;
            c33721b0 = navController;
        } else {
            interfaceC3048aMo12172C.mo12197N(-1768702016);
            map = groupedTypographyMap;
            interfaceC53449i1 = showkaseBrowserScreenMetadata;
            c33721b0 = navController;
            m242979c(map, interfaceC53449i1, c33721b0, new i(navController), interfaceC3048aMo12172C, (i14 & 112) | 520);
            interfaceC3048aMo12172C.mo12221Z();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new j(map, interfaceC53449i1, c33721b0, i14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: e */
    public static final <T> Map<String, List<T>> m242981e(@NotNull Map<String, ? extends List<? extends T>> map, @NotNull InterfaceC53449i1<ShowkaseBrowserScreenMetadata> showkaseBrowserScreenMetadata) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(showkaseBrowserScreenMetadata, "showkaseBrowserScreenMetadata");
        boolean isSearchActive = showkaseBrowserScreenMetadata.getValue().getIsSearchActive();
        if (isSearchActive) {
            String searchQuery = showkaseBrowserScreenMetadata.getValue().getSearchQuery();
            if (isSearchActive == (!(searchQuery == null || StringsKt.m130339n0(searchQuery)))) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    String searchQuery2 = showkaseBrowserScreenMetadata.getValue().getSearchQuery();
                    Intrinsics.m123812g(searchQuery2);
                    if (C77430n.m242967i(searchQuery2, (String) entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return linkedHashMap;
            }
        }
        return map;
    }

    /* renamed from: f */
    public static final int m242982f(@NotNull List<?> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List listM123567b0 = C41070m.m123567b0(list, ShowkaseBrowserComponent.class);
        if (listM123567b0.isEmpty()) {
            return list.size();
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM123567b0) {
            if (hashSet.add(((ShowkaseBrowserComponent) obj).getComponentName())) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }
}
