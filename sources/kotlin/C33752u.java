package kotlin;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.collection.C1742b1;
import androidx.collection.C1748d1;
import androidx.navigation.common.C4604R;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabElement;
import com.google.android.libraries.places.api.model.PlaceTypes;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C33749r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavDestination.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\b\b\u0016\u0018\u0000 j2\u00020\u0001:\u0002k.B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0017¢\u0006\u0004\b \u0010!J\u0019\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0001\u0010#\u001a\u00020\"¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\r2\b\b\u0001\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020$¢\u0006\u0004\b)\u0010*J\u001d\u0010.\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u001b\u00102\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u000100H\u0007¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0002H\u0016¢\u0006\u0004\b4\u00105J\u001a\u00107\u001a\u00020\u001f2\b\u00106\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\"H\u0016¢\u0006\u0004\b9\u0010:R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u00105R.\u0010F\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010>8\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010<R$\u0010P\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00120Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020$0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\"\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020,0Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010ZR,\u0010#\u001a\u00020\"2\b\b\u0001\u0010#\u001a\u00020\"8G@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\\\u001a\u0004\b]\u0010:\"\u0004\b^\u0010_R.\u0010`\u001a\u0004\u0018\u00010\u00022\b\u0010`\u001a\u0004\u0018\u00010\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010<\u001a\u0004\bb\u00105\"\u0004\bc\u0010\u0005R\u001d\u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020,0d8F¢\u0006\u0006\u001a\u0004\be\u0010fR\u0014\u0010i\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bh\u00105¨\u0006l"}, m122960d2 = {"Li7/u;", "", "", "navigatorName", "<init>", "(Ljava/lang/String;)V", "Li7/j0;", "navigator", "(Li7/j0;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "C", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "uriPattern", "k", "Li7/r;", "navDeepLink", "j", "(Li7/r;)V", "Li7/t;", "navDeepLinkRequest", "Li7/u$b;", "B", "(Li7/t;)Li7/u$b;", "previousDestination", "", "o", "(Li7/u;)[I", "", "J", "()Z", "", "id", "Li7/h;", "q", "(I)Li7/h;", "actionId", "action", "D", "(ILi7/h;)V", "argumentName", "Li7/l;", "argument", "b", "(Ljava/lang/String;Li7/l;)V", "Landroid/os/Bundle;", "args", "n", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "d", "Ljava/lang/String;", "w", "Li7/x;", "<set-?>", "e", "Li7/x;", "y", "()Li7/x;", "G", "(Li7/x;)V", LocalState.JSON_PROPERTY_PARENT, PhoneLaunchActivity.TAG, "idName", "", "g", "Ljava/lang/CharSequence;", Defaults.ABLY_VERSION_PARAM, "()Ljava/lang/CharSequence;", "F", "(Ljava/lang/CharSequence;)V", PillElement.JSON_PROPERTY_LABEL, "", "h", "Ljava/util/List;", "deepLinks", "Landroidx/collection/b1;", "i", "Landroidx/collection/b1;", "actions", "", "Ljava/util/Map;", "_arguments", "I", "u", "E", "(I)V", PlaceTypes.ROUTE, "l", "A", "H", "", "s", "()Ljava/util/Map;", Condition.JSON_PROPERTY_ARGUMENTS, "t", TabElement.JSON_PROPERTY_DISPLAY_NAME, "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.u */
/* loaded from: classes12.dex */
public class C33752u {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: n */
    @NotNull
    public static final Map<String, Class<?>> f127566n = new LinkedHashMap();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String navigatorName;

    /* renamed from: e, reason: from kotlin metadata */
    public C33755x parent;

    /* renamed from: f, reason: from kotlin metadata */
    public String idName;

    /* renamed from: g, reason: from kotlin metadata */
    public CharSequence label;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<C33749r> deepLinks;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C1742b1<C33732h> actions;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public Map<String, C33740l> _arguments;

    /* renamed from: k, reason: from kotlin metadata */
    public int id;

    /* renamed from: l, reason: from kotlin metadata */
    public String route;

    /* compiled from: NavDestination.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\f\u0010\rR$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000f*\u00020\u000e8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Li7/u$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "id", "", "b", "(Landroid/content/Context;I)Ljava/lang/String;", PlaceTypes.ROUTE, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "Li7/u;", "Lkotlin/sequences/Sequence;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Li7/u;)Lkotlin/sequences/Sequence;", "getHierarchy$annotations", "(Li7/u;)V", "hierarchy", "", "Ljava/lang/Class;", "classes", "Ljava/util/Map;", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.u$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: NavDestination.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Li7/u;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/u;)Li7/u;"}, m122961k = 3, m122962mv = {1, 6, 0})
        /* renamed from: i7.u$a$a, reason: collision with other inner class name */
        public static final class C89789a extends Lambda implements Function1<C33752u, C33752u> {

            /* renamed from: d */
            public static final C89789a f127576d = new C89789a();

            public C89789a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C33752u invoke(@NotNull C33752u it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getParent();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m100399a(String route) {
            if (route == null) {
                return "";
            }
            return "android-app://androidx.navigation/" + route;
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final String m100400b(@NotNull Context context, int id4) {
            String strValueOf;
            Intrinsics.checkNotNullParameter(context, "context");
            if (id4 <= 16777215) {
                return String.valueOf(id4);
            }
            try {
                strValueOf = context.getResources().getResourceName(id4);
            } catch (Resources.NotFoundException unused) {
                strValueOf = String.valueOf(id4);
            }
            Intrinsics.checkNotNullExpressionValue(strValueOf, "try {\n                co….toString()\n            }");
            return strValueOf;
        }

        @NotNull
        /* renamed from: c */
        public final Sequence<C33752u> m100401c(@NotNull C33752u c33752u) {
            Intrinsics.checkNotNullParameter(c33752u, "<this>");
            return SequencesKt__SequencesKt.m130115i(c33752u, C89789a.f127576d);
        }

        public Companion() {
        }
    }

    /* compiled from: NavDestination.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Li7/u$b;", "", "Li7/u;", "destination", "Landroid/os/Bundle;", "matchingArgs", "", "isExactDeepLink", "hasMatchingAction", "", "mimeTypeMatchLevel", "<init>", "(Li7/u;Landroid/os/Bundle;ZZI)V", "other", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/u$b;)I", "d", "Li7/u;", "b", "()Li7/u;", "e", "Landroid/os/Bundle;", "i", "()Landroid/os/Bundle;", PhoneLaunchActivity.TAG, "Z", "g", "h", "I", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.u$b */
    public static final class b implements Comparable<b> {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final C33752u destination;

        /* renamed from: e, reason: from kotlin metadata */
        public final Bundle matchingArgs;

        /* renamed from: f, reason: from kotlin metadata */
        public final boolean isExactDeepLink;

        /* renamed from: g, reason: from kotlin metadata */
        public final boolean hasMatchingAction;

        /* renamed from: h, reason: from kotlin metadata */
        public final int mimeTypeMatchLevel;

        public b(@NotNull C33752u destination, Bundle bundle, boolean z14, boolean z15, int i14) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            this.destination = destination;
            this.matchingArgs = bundle;
            this.isExactDeepLink = z14;
            this.hasMatchingAction = z15;
            this.mimeTypeMatchLevel = i14;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NotNull b other) {
            Intrinsics.checkNotNullParameter(other, "other");
            boolean z14 = this.isExactDeepLink;
            if (z14 && !other.isExactDeepLink) {
                return 1;
            }
            if (!z14 && other.isExactDeepLink) {
                return -1;
            }
            Bundle bundle = this.matchingArgs;
            if (bundle != null && other.matchingArgs == null) {
                return 1;
            }
            if (bundle == null && other.matchingArgs != null) {
                return -1;
            }
            if (bundle != null) {
                int size = bundle.size();
                Bundle bundle2 = other.matchingArgs;
                Intrinsics.m123812g(bundle2);
                int size2 = size - bundle2.size();
                if (size2 > 0) {
                    return 1;
                }
                if (size2 < 0) {
                    return -1;
                }
            }
            boolean z15 = this.hasMatchingAction;
            if (z15 && !other.hasMatchingAction) {
                return 1;
            }
            if (z15 || !other.hasMatchingAction) {
                return this.mimeTypeMatchLevel - other.mimeTypeMatchLevel;
            }
            return -1;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final C33752u getDestination() {
            return this.destination;
        }

        /* renamed from: i, reason: from getter */
        public final Bundle getMatchingArgs() {
            return this.matchingArgs;
        }
    }

    public C33752u(@NotNull String navigatorName) {
        Intrinsics.checkNotNullParameter(navigatorName, "navigatorName");
        this.navigatorName = navigatorName;
        this.deepLinks = new ArrayList();
        this.actions = new C1742b1<>();
        this._arguments = new LinkedHashMap();
    }

    /* renamed from: p */
    public static /* synthetic */ int[] m100379p(C33752u c33752u, C33752u c33752u2, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDeepLinkIds");
        }
        if ((i14 & 1) != 0) {
            c33752u2 = null;
        }
        return c33752u.m100391o(c33752u2);
    }

    /* renamed from: A, reason: from getter */
    public final String getRoute() {
        return this.route;
    }

    /* renamed from: B */
    public b mo100381B(@NotNull C33751t navDeepLinkRequest) {
        C33752u c33752u;
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        if (this.deepLinks.isEmpty()) {
            return null;
        }
        b bVar = null;
        for (C33749r c33749r : this.deepLinks) {
            Uri uriM100375c = navDeepLinkRequest.getUri();
            Bundle bundleM100334f = uriM100375c != null ? c33749r.m100334f(uriM100375c, this.m100393s()) : null;
            String strM100373a = navDeepLinkRequest.getAction();
            boolean z14 = strM100373a != null && Intrinsics.m123810e(strM100373a, c33749r.getAction());
            String strM100374b = navDeepLinkRequest.getMimeType();
            int iM100336h = strM100374b != null ? c33749r.m100336h(strM100374b) : -1;
            if (bundleM100334f != null || z14 || iM100336h > -1) {
                c33752u = this;
                b bVar2 = new b(c33752u, bundleM100334f, c33749r.getIsExactDeepLink(), z14, iM100336h);
                if (bVar == null || bVar2.compareTo(bVar) > 0) {
                    bVar = bVar2;
                }
            } else {
                c33752u = this;
            }
            this = c33752u;
        }
        return bVar;
    }

    /* renamed from: C */
    public void mo100029C(@NotNull Context context, @NotNull AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, C4604R.styleable.Navigator);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "context.resources.obtain…s, R.styleable.Navigator)");
        m100386H(typedArrayObtainAttributes.getString(C4604R.styleable.Navigator_route));
        if (typedArrayObtainAttributes.hasValue(C4604R.styleable.Navigator_android_id)) {
            m100383E(typedArrayObtainAttributes.getResourceId(C4604R.styleable.Navigator_android_id, 0));
            this.idName = INSTANCE.m100400b(context, this.id);
        }
        this.label = typedArrayObtainAttributes.getText(C4604R.styleable.Navigator_android_label);
        Unit unit = Unit.f159932a;
        typedArrayObtainAttributes.recycle();
    }

    /* renamed from: D */
    public final void m100382D(int actionId, @NotNull C33732h action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (mo100030J()) {
            if (actionId == 0) {
                throw new IllegalArgumentException("Cannot have an action with actionId 0");
            }
            this.actions.m5999l(actionId, action);
        } else {
            throw new UnsupportedOperationException("Cannot add action " + actionId + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
        }
    }

    /* renamed from: E */
    public final void m100383E(int i14) {
        this.id = i14;
        this.idName = null;
    }

    /* renamed from: F */
    public final void m100384F(CharSequence charSequence) {
        this.label = charSequence;
    }

    /* renamed from: G */
    public final void m100385G(C33755x c33755x) {
        this.parent = c33755x;
    }

    /* renamed from: H */
    public final void m100386H(String str) {
        Object next;
        if (str == null) {
            m100383E(0);
        } else {
            if (StringsKt.m130339n0(str)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            String strM100399a = INSTANCE.m100399a(str);
            m100383E(strM100399a.hashCode());
            m100389k(strM100399a);
        }
        List<C33749r> list = this.deepLinks;
        List<C33749r> list2 = list;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((C33749r) next).getUriPattern(), INSTANCE.m100399a(this.route))) {
                    break;
                }
            }
        }
        TypeIntrinsics.m123872a(list2).remove(next);
        this.route = str;
    }

    /* renamed from: J */
    public boolean mo100030J() {
        return true;
    }

    /* renamed from: b */
    public final void m100387b(@NotNull String argumentName, @NotNull C33740l argument) {
        Intrinsics.checkNotNullParameter(argumentName, "argumentName");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this._arguments.put(argumentName, argument);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010c A[EDGE_INSN: B:62:0x010c->B:46:0x010c BREAK  A[LOOP:2: B:30:0x009c->B:65:?], EDGE_INSN: B:63:0x010c->B:46:0x010c BREAK  A[LOOP:2: B:30:0x009c->B:65:?], EDGE_INSN: B:46:0x010c->B:47:0x010d BREAK  A[LOOP:3: B:38:0x00d9->B:69:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C33752u.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        Set<String> setKeySet;
        int i14 = this.id * 31;
        String str = this.route;
        int iHashCode = i14 + (str != null ? str.hashCode() : 0);
        for (C33749r c33749r : this.deepLinks) {
            int i15 = iHashCode * 31;
            String strM100339k = c33749r.getUriPattern();
            int iHashCode2 = (i15 + (strM100339k != null ? strM100339k.hashCode() : 0)) * 31;
            String strM100332d = c33749r.getAction();
            int iHashCode3 = (iHashCode2 + (strM100332d != null ? strM100332d.hashCode() : 0)) * 31;
            String strM100335g = c33749r.getMimeType();
            iHashCode = iHashCode3 + (strM100335g != null ? strM100335g.hashCode() : 0);
        }
        Iterator itM6032a = C1748d1.m6032a(this.actions);
        while (itM6032a.hasNext()) {
            C33732h c33732h = (C33732h) itM6032a.next();
            int iM100148b = ((iHashCode * 31) + c33732h.getDestinationId()) * 31;
            C33725d0 c33725d0M100149c = c33732h.getNavOptions();
            iHashCode = iM100148b + (c33725d0M100149c != null ? c33725d0M100149c.hashCode() : 0);
            Bundle bundleM100147a = c33732h.getDefaultArguments();
            if (bundleM100147a != null && (setKeySet = bundleM100147a.keySet()) != null) {
                Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet()");
                for (String str2 : setKeySet) {
                    int i16 = iHashCode * 31;
                    Bundle bundleM100147a2 = c33732h.getDefaultArguments();
                    Intrinsics.m123812g(bundleM100147a2);
                    Object obj = bundleM100147a2.get(str2);
                    iHashCode = i16 + (obj != null ? obj.hashCode() : 0);
                }
            }
        }
        for (String str3 : m100393s().keySet()) {
            int iHashCode4 = ((iHashCode * 31) + str3.hashCode()) * 31;
            C33740l c33740l = m100393s().get(str3);
            iHashCode = iHashCode4 + (c33740l != null ? c33740l.hashCode() : 0);
        }
        return iHashCode;
    }

    /* renamed from: j */
    public final void m100388j(@NotNull C33749r navDeepLink) {
        Intrinsics.checkNotNullParameter(navDeepLink, "navDeepLink");
        Map<String, C33740l> mapM100393s = m100393s();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, C33740l> entry : mapM100393s.entrySet()) {
            C33740l value = entry.getValue();
            if (!value.getIsNullable() && !value.getIsDefaultValuePresent()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!navDeepLink.m100333e().contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            this.deepLinks.add(navDeepLink);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + navDeepLink.getUriPattern() + " can't be used to open destination " + this + ".\nFollowing required arguments are missing: " + arrayList).toString());
    }

    /* renamed from: k */
    public final void m100389k(@NotNull String uriPattern) {
        Intrinsics.checkNotNullParameter(uriPattern, "uriPattern");
        m100388j(new C33749r.a().m100345d(uriPattern).m100342a());
    }

    /* renamed from: n */
    public final Bundle m100390n(Bundle args) {
        Map<String, C33740l> map;
        if (args == null && ((map = this._arguments) == null || map.isEmpty())) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (Map.Entry<String, C33740l> entry : this._arguments.entrySet()) {
            entry.getValue().m100185d(entry.getKey(), bundle);
        }
        if (args != null) {
            bundle.putAll(args);
            for (Map.Entry<String, C33740l> entry2 : this._arguments.entrySet()) {
                String key = entry2.getKey();
                C33740l value = entry2.getValue();
                if (!value.m100186e(key, bundle)) {
                    throw new IllegalArgumentException(("Wrong argument type for '" + key + "' in argument bundle. " + value.m100182a().getName() + " expected.").toString());
                }
            }
        }
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    @kotlin.jvm.JvmOverloads
    @org.jetbrains.annotations.NotNull
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] m100391o(kotlin.C33752u r5) {
        /*
            r4 = this;
            kotlin.collections.ArrayDeque r0 = new kotlin.collections.ArrayDeque
            r0.<init>()
        L5:
            kotlin.jvm.internal.Intrinsics.m123812g(r4)
            i7.x r1 = r4.parent
            if (r5 == 0) goto Lf
            i7.x r2 = r5.parent
            goto L10
        Lf:
            r2 = 0
        L10:
            if (r2 == 0) goto L23
            i7.x r2 = r5.parent
            kotlin.jvm.internal.Intrinsics.m123812g(r2)
            int r3 = r4.id
            i7.u r2 = r2.m100410M(r3)
            if (r2 != r4) goto L23
            r0.addFirst(r4)
            goto L39
        L23:
            if (r1 == 0) goto L2d
            int r2 = r1.getStartDestId()
            int r3 = r4.id
            if (r2 == r3) goto L30
        L2d:
            r0.addFirst(r4)
        L30:
            boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r1, r5)
            if (r4 == 0) goto L37
            goto L39
        L37:
            if (r1 != 0) goto L69
        L39:
            java.util.List r4 = kotlin.collections.CollectionsKt.m123352q1(r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.C41064g.m123540y(r4, r0)
            r5.<init>(r0)
            java.util.Iterator r4 = r4.iterator()
        L4e:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L64
            java.lang.Object r0 = r4.next()
            i7.u r0 = (kotlin.C33752u) r0
            int r0 = r0.id
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.add(r0)
            goto L4e
        L64:
            int[] r4 = kotlin.collections.CollectionsKt.m123350p1(r5)
            return r4
        L69:
            r4 = r1
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C33752u.m100391o(i7.u):int[]");
    }

    /* renamed from: q */
    public final C33732h m100392q(int id4) {
        C33732h c33732hM5994g = this.actions.m5997j() ? null : this.actions.m5994g(id4);
        if (c33732hM5994g != null) {
            return c33732hM5994g;
        }
        C33755x c33755x = this.parent;
        if (c33755x != null) {
            return c33755x.m100392q(id4);
        }
        return null;
    }

    @NotNull
    /* renamed from: s */
    public final Map<String, C33740l> m100393s() {
        return C41077t.m123604x(this._arguments);
    }

    @NotNull
    /* renamed from: t */
    public String mo100394t() {
        String str = this.idName;
        return str == null ? String.valueOf(this.id) : str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(getClass().getSimpleName());
        sb4.append("(");
        String str = this.idName;
        if (str == null) {
            sb4.append("0x");
            sb4.append(Integer.toHexString(this.id));
        } else {
            sb4.append(str);
        }
        sb4.append(")");
        String str2 = this.route;
        if (str2 != null && !StringsKt.m130339n0(str2)) {
            sb4.append(" route=");
            sb4.append(this.route);
        }
        if (this.label != null) {
            sb4.append(" label=");
            sb4.append(this.label);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    /* renamed from: u, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: v, reason: from getter */
    public final CharSequence getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final String getNavigatorName() {
        return this.navigatorName;
    }

    /* renamed from: y, reason: from getter */
    public final C33755x getParent() {
        return this.parent;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C33752u(@NotNull AbstractC33737j0<? extends C33752u> navigator) {
        this(C33739k0.INSTANCE.m100180a(navigator.getClass()));
        Intrinsics.checkNotNullParameter(navigator, "navigator");
    }
}
