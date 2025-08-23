package p260g4;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.properties.ReadOnlyProperty;
import org.jetbrains.annotations.NotNull;
import p199e4.InterfaceC23922c;
import p199e4.InterfaceC23924e;
import p229f4.C26335b;
import p278h4.AbstractC31320d;
import xv3.C84060e1;
import xv3.C84107p0;
import xv3.C84137w2;
import xv3.InterfaceC84103o0;

/* compiled from: PreferenceDataStoreDelegate.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ae\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\r0\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022 \b\u0002\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u00070\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"", "name", "Lf4/b;", "Lh4/d;", "corruptionHandler", "Lkotlin/Function1;", "Landroid/content/Context;", "", "Le4/c;", "produceMigrations", "Lxv3/o0;", "scope", "Lkotlin/properties/ReadOnlyProperty;", "Le4/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lf4/b;Lkotlin/jvm/functions/Function1;Lxv3/o0;)Lkotlin/properties/ReadOnlyProperty;", "datastore-preferences_release"}, m122961k = 2, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: g4.a */
/* loaded from: classes.dex */
public final class C28857a {

    /* compiled from: PreferenceDataStoreDelegate.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Landroid/content/Context;", "it", "", "Le4/c;", "Lh4/d;", "<anonymous>", "(Landroid/content/Context;)Ljava/util/List;"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: g4.a$a */
    public static final class a extends Lambda implements Function1<Context, List<? extends InterfaceC23922c<AbstractC31320d>>> {

        /* renamed from: d */
        public static final a f107028d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<InterfaceC23922c<AbstractC31320d>> invoke(@NotNull Context it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return C41063f.m123527n();
        }
    }

    @NotNull
    /* renamed from: a */
    public static final ReadOnlyProperty<Context, InterfaceC23924e<AbstractC31320d>> m85934a(@NotNull String name, C26335b<AbstractC31320d> c26335b, @NotNull Function1<? super Context, ? extends List<? extends InterfaceC23922c<AbstractC31320d>>> produceMigrations, @NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(produceMigrations, "produceMigrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new C28859c(name, c26335b, produceMigrations, scope);
    }

    /* renamed from: b */
    public static /* synthetic */ ReadOnlyProperty m85935b(String str, C26335b c26335b, Function1 function1, InterfaceC84103o0 interfaceC84103o0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            c26335b = null;
        }
        if ((i14 & 4) != 0) {
            function1 = a.f107028d;
        }
        if ((i14 & 8) != 0) {
            interfaceC84103o0 = C84107p0.m264714a(C84060e1.m264495b().plus(C84137w2.m264752b(null, 1, null)));
        }
        return m85934a(str, c26335b, function1, interfaceC84103o0);
    }
}
