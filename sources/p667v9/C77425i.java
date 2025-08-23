package p667v9;

import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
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
import org.jetbrains.annotations.NotNull;
import p636u9.C75082d;
import p636u9.EnumC75084f;
import p636u9.EnumC75085g;
import p636u9.ShowkaseBrowserScreenMetadata;
import p658v0.C76975c;

/* compiled from: ShowkaseCategoriesScreen.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\n\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\u0012\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ln0/i1;", "Lu9/c;", "showkaseBrowserScreenMetadata", "Li7/b0;", "navController", "", "Lu9/f;", "", "categoryMetadataMap", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/i1;Li7/b0;Ljava/util/Map;Landroidx/compose/runtime/a;I)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/appcompat/app/AppCompatActivity;Ln0/i1;)V", "Lkotlin/Function0;", "onBackPressOnRoot", "d", "(Ln0/i1;Li7/b0;Lkotlin/jvm/functions/Function0;)V", "showkase_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v9.i */
/* loaded from: classes12.dex */
public final class C77425i {

    /* compiled from: ShowkaseCategoriesScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v9.i$a */
    public static final class a extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<EnumC75084f, Integer> f314707d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314708e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314709f;

        /* compiled from: ShowkaseCategoriesScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: v9.i$a$a, reason: collision with other inner class name */
        public static final class C90222a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314710d;

            /* renamed from: e */
            public final /* synthetic */ EnumC75084f f314711e;

            /* renamed from: f */
            public final /* synthetic */ C33721b0 f314712f;

            /* compiled from: ShowkaseCategoriesScreen.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: v9.i$a$a$a, reason: collision with other inner class name */
            public static final class C90223a extends Lambda implements Function1<ShowkaseBrowserScreenMetadata, ShowkaseBrowserScreenMetadata> {

                /* renamed from: d */
                public static final C90223a f314713d = new C90223a();

                public C90223a() {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ShowkaseBrowserScreenMetadata invoke(@NotNull ShowkaseBrowserScreenMetadata update) {
                    Intrinsics.checkNotNullParameter(update, "$this$update");
                    return ShowkaseBrowserScreenMetadata.m235351b(update, null, null, null, null, false, null, 14, null);
                }
            }

            /* compiled from: ShowkaseCategoriesScreen.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: v9.i$a$a$b */
            public /* synthetic */ class b {

                /* renamed from: a */
                public static final /* synthetic */ int[] f314714a;

                static {
                    int[] iArr = new int[EnumC75084f.values().length];
                    try {
                        iArr[EnumC75084f.COMPONENTS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC75084f.COLORS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC75084f.TYPOGRAPHY.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f314714a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90222a(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, EnumC75084f enumC75084f, C33721b0 c33721b0) {
                super(0);
                this.f314710d = interfaceC53449i1;
                this.f314711e = enumC75084f;
                this.f314712f = c33721b0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C75082d.m235362d(this.f314710d, C90223a.f314713d);
                int i14 = b.f314714a[this.f314711e.ordinal()];
                if (i14 == 1) {
                    C77424h.m242909w(this.f314712f, EnumC75085g.COMPONENT_GROUPS);
                } else if (i14 == 2) {
                    C77424h.m242909w(this.f314712f, EnumC75085g.COLOR_GROUPS);
                } else {
                    if (i14 != 3) {
                        return;
                    }
                    C77424h.m242909w(this.f314712f, EnumC75085g.TYPOGRAPHY_GROUPS);
                }
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.i$a$b */
        public static final class b extends Lambda implements Function1 {

            /* renamed from: d */
            public static final b f314715d = new b();

            public b() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((Map.Entry<? extends EnumC75084f, ? extends Integer>) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(Map.Entry<? extends EnumC75084f, ? extends Integer> entry) {
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.i$a$c */
        public static final class c extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ Function1 f314716d;

            /* renamed from: e */
            public final /* synthetic */ List f314717e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Function1 function1, List list) {
                super(1);
                this.f314716d = function1;
                this.f314717e = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                return this.f314716d.invoke(this.f314717e.get(i14));
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.i$a$d */
        public static final class d extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f314718d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1 f314719e;

            /* renamed from: f */
            public final /* synthetic */ C33721b0 f314720f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(List list, InterfaceC53449i1 interfaceC53449i1, C33721b0 c33721b0) {
                super(4);
                this.f314718d = list;
                this.f314719e = interfaceC53449i1;
                this.f314720f = c33721b0;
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
                Map.Entry entry = (Map.Entry) this.f314718d.get(i14);
                EnumC75084f enumC75084f = (EnumC75084f) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                Locale defaultLocale = Locale.getDefault();
                String strName = enumC75084f.name();
                Intrinsics.checkNotNullExpressionValue(defaultLocale, "defaultLocale");
                String lowerCase = strName.toLowerCase(defaultLocale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() > 0) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append((Object) CharsKt.m130184c(lowerCase.charAt(0), defaultLocale));
                    String strSubstring = lowerCase.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                    sb4.append(strSubstring);
                    lowerCase = sb4.toString();
                }
                C77419c.m242873c(lowerCase + " (" + iIntValue + ")", new C90222a(this.f314719e, enumC75084f, this.f314720f), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Map<EnumC75084f, Integer> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
            super(1);
            this.f314707d = map;
            this.f314708e = interfaceC53449i1;
            this.f314709f = c33721b0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            List listQ1 = CollectionsKt.m123352q1(this.f314707d.entrySet());
            InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1 = this.f314708e;
            C33721b0 c33721b0 = this.f314709f;
            LazyColumn.mo7967j(listQ1.size(), null, new c(b.f314715d, listQ1), C76975c.m241306c(-632812321, true, new d(listQ1, interfaceC53449i1, c33721b0)));
        }
    }

    /* compiled from: ShowkaseCategoriesScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.i$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AppCompatActivity f314721d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314722e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AppCompatActivity appCompatActivity, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1) {
            super(0);
            this.f314721d = appCompatActivity;
            this.f314722e = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C77425i.m242928c(this.f314721d, this.f314722e);
        }
    }

    /* compiled from: ShowkaseCategoriesScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.i$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314723d;

        /* renamed from: e */
        public final /* synthetic */ C33721b0 f314724e;

        /* renamed from: f */
        public final /* synthetic */ Map<EnumC75084f, Integer> f314725f;

        /* renamed from: g */
        public final /* synthetic */ int f314726g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, Map<EnumC75084f, Integer> map, int i14) {
            super(2);
            this.f314723d = interfaceC53449i1;
            this.f314724e = c33721b0;
            this.f314725f = map;
            this.f314726g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77425i.m242926a(this.f314723d, this.f314724e, this.f314725f, interfaceC3048a, C53512x1.m167679a(this.f314726g | 1));
        }
    }

    /* renamed from: a */
    public static final void m242926a(@NotNull InterfaceC53449i1<ShowkaseBrowserScreenMetadata> showkaseBrowserScreenMetadata, @NotNull C33721b0 navController, @NotNull Map<EnumC75084f, Integer> categoryMetadataMap, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(showkaseBrowserScreenMetadata, "showkaseBrowserScreenMetadata");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(categoryMetadataMap, "categoryMetadataMap");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1029290343);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1029290343, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseCategoriesScreen (ShowkaseCategoriesScreen.kt:18)");
        }
        Object objMo12231e = interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        Intrinsics.m123813h(objMo12231e, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        C2080b.m7739a(null, null, null, false, null, null, null, false, new a(categoryMetadataMap, showkaseBrowserScreenMetadata, navController), interfaceC3048aMo12172C, 0, SuggestionResultType.REGION);
        C77417a.m242866a(new b((AppCompatActivity) objMo12231e, showkaseBrowserScreenMetadata), interfaceC3048aMo12172C, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new c(showkaseBrowserScreenMetadata, navController, categoryMetadataMap, i14));
    }

    /* renamed from: c */
    public static final void m242928c(AppCompatActivity appCompatActivity, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1) {
        if (interfaceC53449i1.getValue().getIsSearchActive()) {
            C75082d.m235360b(interfaceC53449i1);
        } else {
            appCompatActivity.finish();
        }
    }

    /* renamed from: d */
    public static final void m242929d(@NotNull InterfaceC53449i1<ShowkaseBrowserScreenMetadata> showkaseBrowserScreenMetadata, @NotNull C33721b0 navController, @NotNull Function0<Unit> onBackPressOnRoot) {
        Intrinsics.checkNotNullParameter(showkaseBrowserScreenMetadata, "showkaseBrowserScreenMetadata");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(onBackPressOnRoot, "onBackPressOnRoot");
        if (showkaseBrowserScreenMetadata.getValue().getIsSearchActive()) {
            C75082d.m235360b(showkaseBrowserScreenMetadata);
            return;
        }
        C33752u c33752uM100252C = navController.m100252C();
        if (c33752uM100252C != null && c33752uM100252C.getId() == navController.m100256E().getStartDestId()) {
            onBackPressOnRoot.invoke();
        } else {
            C75082d.m235359a(showkaseBrowserScreenMetadata);
            C77424h.m242909w(navController, EnumC75085g.SHOWKASE_CATEGORIES);
        }
    }
}
