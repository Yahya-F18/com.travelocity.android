package p338j7;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.Iterator;
import java.util.List;
import kotlin.C33728f;
import kotlin.C33744n;
import kotlin.C33749r;
import kotlin.C33756y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p338j7.C36202d;

/* compiled from: NavGraphBuilder.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aM\u0010\f\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Li7/y;", "", PlaceTypes.ROUTE, "", "Li7/f;", Condition.JSON_PROPERTY_ARGUMENTS, "Li7/r;", "deepLinks", "Lkotlin/Function1;", "Li7/n;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/y;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V", "navigation-compose_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: j7.i */
/* loaded from: classes12.dex */
public final class C36207i {
    /* renamed from: a */
    public static final void m108289a(@NotNull C33756y c33756y, @NotNull String route, @NotNull List<C33728f> arguments, @NotNull List<C33749r> deepLinks, @NotNull Function3<? super C33744n, ? super InterfaceC3048a, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(deepLinks, "deepLinks");
        Intrinsics.checkNotNullParameter(content, "content");
        C36202d.b bVar = new C36202d.b((C36202d) c33756y.getProvider().m100177d(C36202d.class), content);
        bVar.m100386H(route);
        for (C33728f c33728f : arguments) {
            bVar.m100387b(c33728f.getName(), c33728f.getArgument());
        }
        Iterator<T> it = deepLinks.iterator();
        while (it.hasNext()) {
            bVar.m100388j((C33749r) it.next());
        }
        c33756y.m100425c(bVar);
    }

    /* renamed from: b */
    public static /* synthetic */ void m108290b(C33756y c33756y, String str, List list, List list2, Function3 function3, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            list = C41063f.m123527n();
        }
        if ((i14 & 4) != 0) {
            list2 = C41063f.m123527n();
        }
        m108289a(c33756y, str, list, list2, function3);
    }
}
