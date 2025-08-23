package p667v9;

import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.C33721b0;
import kotlin.C33752u;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p636u9.C75082d;
import p636u9.EnumC75085g;
import p636u9.ShowkaseBrowserScreenMetadata;
import p636u9.ShowkaseBrowserTypography;
import p658v0.C76975c;

/* compiled from: ShowkaseTypographyInAGroupScreen.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a?\u0010\u000b\u001a\u00020\n2\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a;\u0010\u0011\u001a\u00020\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"", "", "", "Lu9/e;", "groupedTypographyMap", "Ln0/i1;", "Lu9/c;", "showkaseBrowserScreenMetadata", "Li7/b0;", "navController", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Ln0/i1;Li7/b0;Landroidx/compose/runtime/a;I)V", "", "noGroups", "Lkotlin/Function0;", "onBackPressOnRoot", "d", "(Ln0/i1;ZLi7/b0;Lkotlin/jvm/functions/Function0;)V", "list", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Lu9/c;)Ljava/util/List;", "showkase_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v9.r */
/* loaded from: classes12.dex */
public final class C77434r {

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v9.r$a */
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d(((ShowkaseBrowserTypography) t14).getTypographyName(), ((ShowkaseBrowserTypography) t15).getTypographyName());
        }
    }

    /* compiled from: ShowkaseTypographyInAGroupScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v9.r$b */
    public static final class b extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ShowkaseBrowserTypography> f314888d;

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.r$b$a */
        public static final class a extends Lambda implements Function1 {

            /* renamed from: d */
            public static final a f314889d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((ShowkaseBrowserTypography) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ShowkaseBrowserTypography showkaseBrowserTypography) {
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.r$b$b, reason: collision with other inner class name */
        public static final class C90230b extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ Function1 f314890d;

            /* renamed from: e */
            public final /* synthetic */ List f314891e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90230b(Function1 function1, List list) {
                super(1);
                this.f314890d = function1;
                this.f314891e = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                return this.f314890d.invoke(this.f314891e.get(i14));
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.r$b$c */
        public static final class c extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f314892d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(List list) {
                super(4);
                this.f314892d = list;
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
                    i16 = i15 | (interfaceC3048a.mo12268t(items) ? 4 : 2);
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
                ShowkaseBrowserTypography showkaseBrowserTypography = (ShowkaseBrowserTypography) this.f314892d.get(i14);
                String typographyName = showkaseBrowserTypography.getTypographyName();
                if (typographyName.length() > 0) {
                    StringBuilder sb4 = new StringBuilder();
                    char cCharAt = typographyName.charAt(0);
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                    sb4.append((Object) CharsKt.m130184c(cCharAt, locale));
                    String strSubstring = typographyName.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                    sb4.append(strSubstring);
                    typographyName = sb4.toString();
                }
                C2711a4.m10603b(typographyName, C1998d1.m7348k(InterfaceC2082c.m7746d(items, Modifier.INSTANCE, 0.0f, 1, null), C77422f.m242884c()), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, showkaseBrowserTypography.getTextStyle(), interfaceC3048a, 0, 0, 65532);
                C2809s0.m11172a(null, 0L, 0.0f, 0.0f, interfaceC3048a, 0, 15);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<ShowkaseBrowserTypography> list) {
            super(1);
            this.f314888d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            List<ShowkaseBrowserTypography> list = this.f314888d;
            LazyColumn.mo7967j(list.size(), null, new C90230b(a.f314889d, list), C76975c.m241306c(-632812321, true, new c(list)));
        }
    }

    /* compiled from: ShowkaseTypographyInAGroupScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.r$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314893d;

        /* renamed from: e */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserTypography>> f314894e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314895f;

        /* renamed from: g */
        public final /* synthetic */ AppCompatActivity f314896g;

        /* compiled from: ShowkaseTypographyInAGroupScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: v9.r$c$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ AppCompatActivity f314897d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppCompatActivity appCompatActivity) {
                super(0);
                this.f314897d = appCompatActivity;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f314897d.finish();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, Map<String, ? extends List<ShowkaseBrowserTypography>> map, C33721b0 c33721b0, AppCompatActivity appCompatActivity) {
            super(0);
            this.f314893d = interfaceC53449i1;
            this.f314894e = map;
            this.f314895f = c33721b0;
            this.f314896g = appCompatActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C77434r.m242988d(this.f314893d, this.f314894e.size() == 1, this.f314895f, new a(this.f314896g));
        }
    }

    /* compiled from: ShowkaseTypographyInAGroupScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.r$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserTypography>> f314898d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314899e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314900f;

        /* renamed from: g */
        public final /* synthetic */ int f314901g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Map<String, ? extends List<ShowkaseBrowserTypography>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, int i14) {
            super(2);
            this.f314898d = map;
            this.f314899e = interfaceC53449i1;
            this.f314900f = c33721b0;
            this.f314901g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77434r.m242985a(this.f314898d, this.f314899e, this.f314900f, interfaceC3048a, C53512x1.m167679a(this.f314901g | 1));
        }
    }

    /* compiled from: ShowkaseTypographyInAGroupScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.r$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserTypography>> f314902d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314903e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314904f;

        /* renamed from: g */
        public final /* synthetic */ int f314905g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Map<String, ? extends List<ShowkaseBrowserTypography>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, int i14) {
            super(2);
            this.f314902d = map;
            this.f314903e = interfaceC53449i1;
            this.f314904f = c33721b0;
            this.f314905g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77434r.m242985a(this.f314902d, this.f314903e, this.f314904f, interfaceC3048a, C53512x1.m167679a(this.f314905g | 1));
        }
    }

    /* renamed from: a */
    public static final void m242985a(@NotNull Map<String, ? extends List<ShowkaseBrowserTypography>> groupedTypographyMap, @NotNull InterfaceC53449i1<ShowkaseBrowserScreenMetadata> showkaseBrowserScreenMetadata, @NotNull C33721b0 navController, InterfaceC3048a interfaceC3048a, int i14) {
        List listF1;
        Intrinsics.checkNotNullParameter(groupedTypographyMap, "groupedTypographyMap");
        Intrinsics.checkNotNullParameter(showkaseBrowserScreenMetadata, "showkaseBrowserScreenMetadata");
        Intrinsics.checkNotNullParameter(navController, "navController");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1717359353);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1717359353, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseTypographyInAGroupScreen (ShowkaseTypographyInAGroupScreen.kt:25)");
        }
        Object objMo12231e = interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        Intrinsics.m123813h(objMo12231e, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        AppCompatActivity appCompatActivity = (AppCompatActivity) objMo12231e;
        List<ShowkaseBrowserTypography> list = groupedTypographyMap.get(showkaseBrowserScreenMetadata.getValue().getCurrentGroup());
        if (list == null || (listF1 = CollectionsKt.m123330f1(list, new a())) == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F == null) {
                return;
            }
            interfaceC53450i2Mo12181F.mo12535a(new e(groupedTypographyMap, showkaseBrowserScreenMetadata, navController, i14));
            return;
        }
        C2080b.m7739a(C3519q2.m15206a(C2043r1.m7571f(C1882e.m6778d(Modifier.INSTANCE, Color.INSTANCE.m13139i(), null, 2, null), 0.0f, 1, null), "TypographyInAGroupList"), null, null, false, null, null, null, false, new b(m242987c(listF1, showkaseBrowserScreenMetadata.getValue())), interfaceC3048aMo12172C, 0, 254);
        C77417a.m242866a(new c(showkaseBrowserScreenMetadata, groupedTypographyMap, navController, appCompatActivity), interfaceC3048aMo12172C, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 == null) {
            return;
        }
        interfaceC53450i2Mo12181F2.mo12535a(new d(groupedTypographyMap, showkaseBrowserScreenMetadata, navController, i14));
    }

    /* renamed from: c */
    public static final List<ShowkaseBrowserTypography> m242987c(List<ShowkaseBrowserTypography> list, ShowkaseBrowserScreenMetadata showkaseBrowserScreenMetadata) {
        boolean isSearchActive = showkaseBrowserScreenMetadata.getIsSearchActive();
        if (isSearchActive) {
            String searchQuery = showkaseBrowserScreenMetadata.getSearchQuery();
            if (isSearchActive == (!(searchQuery == null || StringsKt.m130339n0(searchQuery)))) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    String searchQuery2 = showkaseBrowserScreenMetadata.getSearchQuery();
                    Intrinsics.m123812g(searchQuery2);
                    if (C77430n.m242967i(searchQuery2, ((ShowkaseBrowserTypography) obj).getTypographyName())) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        }
        return list;
    }

    /* renamed from: d */
    public static final void m242988d(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, boolean z14, C33721b0 c33721b0, Function0<Unit> function0) {
        if (interfaceC53449i1.getValue().getIsSearchActive()) {
            C75082d.m235360b(interfaceC53449i1);
            return;
        }
        if (!z14) {
            C75082d.m235359a(interfaceC53449i1);
            C77424h.m242909w(c33721b0, EnumC75085g.TYPOGRAPHY_GROUPS);
            return;
        }
        C75082d.m235359a(interfaceC53449i1);
        C33752u c33752uM100252C = c33721b0.m100252C();
        if (c33752uM100252C == null || c33752uM100252C.getId() != c33721b0.m100256E().getStartDestId()) {
            C77424h.m242909w(c33721b0, EnumC75085g.SHOWKASE_CATEGORIES);
        } else {
            function0.invoke();
        }
    }
}
