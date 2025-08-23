package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C33752u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavDestinationBuilder.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0003B-\b\u0000\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\fJ\u000f\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\"0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\"\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020+0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010$¨\u0006."}, m122960d2 = {"Li7/v;", "Li7/u;", "D", "", "Li7/j0;", "navigator", "", "id", "", PlaceTypes.ROUTE, "<init>", "(Li7/j0;ILjava/lang/String;)V", "(Li7/j0;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li7/u;", "Li7/j0;", "getNavigator", "()Li7/j0;", "b", "I", "getId", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "", "d", "Ljava/lang/CharSequence;", "getLabel", "()Ljava/lang/CharSequence;", "setLabel", "(Ljava/lang/CharSequence;)V", PillElement.JSON_PROPERTY_LABEL, "", "Li7/l;", "e", "Ljava/util/Map;", Condition.JSON_PROPERTY_ARGUMENTS, "", "Li7/r;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "deepLinks", "Li7/h;", "g", "actions", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.v */
/* loaded from: classes12.dex */
public class C33753v<D extends C33752u> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC33737j0<? extends D> navigator;

    /* renamed from: b, reason: from kotlin metadata */
    public final int id;

    /* renamed from: c, reason: from kotlin metadata */
    public final String route;

    /* renamed from: d, reason: from kotlin metadata */
    public CharSequence label;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Map<String, C33740l> arguments;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public List<C33749r> deepLinks;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Map<Integer, C33732h> actions;

    public C33753v(@NotNull AbstractC33737j0<? extends D> navigator, int i14, String str) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        this.navigator = navigator;
        this.id = i14;
        this.route = str;
        this.arguments = new LinkedHashMap();
        this.deepLinks = new ArrayList();
        this.actions = new LinkedHashMap();
    }

    @NotNull
    /* renamed from: a */
    public D mo100406a() {
        D d14 = (D) this.navigator.mo100024a();
        String str = this.route;
        if (str != null) {
            d14.m100386H(str);
        }
        int i14 = this.id;
        if (i14 != -1) {
            d14.m100383E(i14);
        }
        d14.m100384F(this.label);
        for (Map.Entry<String, C33740l> entry : this.arguments.entrySet()) {
            d14.m100387b(entry.getKey(), entry.getValue());
        }
        Iterator<T> it = this.deepLinks.iterator();
        while (it.hasNext()) {
            d14.m100388j((C33749r) it.next());
        }
        for (Map.Entry<Integer, C33732h> entry2 : this.actions.entrySet()) {
            d14.m100382D(entry2.getKey().intValue(), entry2.getValue());
        }
        return d14;
    }

    /* renamed from: b, reason: from getter */
    public final String getRoute() {
        return this.route;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C33753v(@NotNull AbstractC33737j0<? extends D> navigator, String str) {
        this(navigator, -1, str);
        Intrinsics.checkNotNullParameter(navigator, "navigator");
    }
}
