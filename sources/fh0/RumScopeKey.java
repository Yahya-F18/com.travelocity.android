package fh0;

import android.app.Activity;
import android.content.ComponentName;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.C33722c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p373k7.C38791c;
import p373k7.C38793e;

/* compiled from: RumScopeKey.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0011B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0013\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lfh0/h;", "", "", "id", "url", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: fh0.h, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class RumScopeKey {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String url;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* compiled from: RumScopeKey.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lfh0/h$a;", "", "<init>", "()V", Element.JSON_PROPERTY_KEY, "", "name", "Lfh0/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Ljava/lang/String;)Lfh0/h;", "e", "(Ljava/lang/Object;)Ljava/lang/String;", "g", PhoneLaunchActivity.TAG, "Landroid/content/ComponentName;", "d", "(Landroid/content/ComponentName;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;)Landroid/content/ComponentName;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ RumScopeKey m80980b(Companion companion, Object obj, String str, int i14, Object obj2) {
            if ((i14 & 2) != 0) {
                str = null;
            }
            return companion.m80981a(obj, str);
        }

        @NotNull
        /* renamed from: a */
        public final RumScopeKey m80981a(@NotNull Object key, String name) {
            Intrinsics.checkNotNullParameter(key, "key");
            ComponentName componentNameM80982c = m80982c(key);
            if (componentNameM80982c == null) {
                String strM80984e = m80984e(key);
                String strM80986g = m80986g(key);
                if (name == null) {
                    name = m80985f(key);
                }
                return new RumScopeKey(strM80984e, strM80986g, name);
            }
            String str = componentNameM80982c.getClassName() + "@" + System.identityHashCode(key);
            String strM80983d = m80983d(componentNameM80982c);
            if (name == null) {
                name = componentNameM80982c.getClassName();
                Intrinsics.checkNotNullExpressionValue(name, "componentName.className");
            }
            return new RumScopeKey(str, strM80983d, name);
        }

        /* renamed from: c */
        public final ComponentName m80982c(Object key) {
            if (key instanceof Activity) {
                return ((Activity) key).getComponentName();
            }
            if (key instanceof C33722c.b) {
                return ((C33722c.b) key).m100032L();
            }
            return null;
        }

        /* renamed from: d */
        public final String m80983d(ComponentName key) {
            String packageName = key.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "key.packageName");
            if (packageName.length() == 0) {
                String className = key.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "key.className");
                return className;
            }
            String className2 = key.getClassName();
            Intrinsics.checkNotNullExpressionValue(className2, "key.className");
            if (C41405k.m130413P(className2, key.getPackageName() + TypeaheadConstants.DOT_VALUE, false, 2, null)) {
                String className3 = key.getClassName();
                Intrinsics.checkNotNullExpressionValue(className3, "key.className");
                return className3;
            }
            String className4 = key.getClassName();
            Intrinsics.checkNotNullExpressionValue(className4, "key.className");
            if (StringsKt.m130299T(className4, '.', false, 2, null)) {
                String className5 = key.getClassName();
                Intrinsics.checkNotNullExpressionValue(className5, "key.className");
                return className5;
            }
            return key.getPackageName() + TypeaheadConstants.DOT_VALUE + key.getClassName();
        }

        /* renamed from: e */
        public final String m80984e(Object key) {
            if (key instanceof String) {
                return (String) key;
            }
            if (key instanceof Number) {
                return key.toString();
            }
            if (key instanceof Enum) {
                return key.getClass().getName() + "@" + ((Enum) key).name();
            }
            if (key instanceof C38791c.b) {
                C38791c.b bVar = (C38791c.b) key;
                return bVar.m115973K() + "#" + bVar.getId();
            }
            if (!(key instanceof C38793e.b)) {
                return key.toString();
            }
            C38793e.b bVar2 = (C38793e.b) key;
            return bVar2.m115979K() + "#" + bVar2.getId();
        }

        /* renamed from: f */
        public final String m80985f(Object key) {
            if (key instanceof String) {
                return (String) key;
            }
            if (key instanceof Number) {
                return key.toString();
            }
            if (key instanceof Enum) {
                return ((Enum) key).name();
            }
            if (key instanceof C38791c.b) {
                return ((C38791c.b) key).m115973K();
            }
            if (key instanceof C38793e.b) {
                return ((C38793e.b) key).m115979K();
            }
            String name = key.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "key.javaClass.name");
            return name;
        }

        /* renamed from: g */
        public final String m80986g(Object key) {
            if (key instanceof String) {
                return (String) key;
            }
            if (key instanceof Number) {
                return key.toString();
            }
            if (key instanceof Enum) {
                return key.getClass().getName() + TypeaheadConstants.DOT_VALUE + ((Enum) key).name();
            }
            if (key instanceof C38791c.b) {
                return ((C38791c.b) key).m115973K();
            }
            if (key instanceof C38793e.b) {
                return ((C38793e.b) key).m115979K();
            }
            String canonicalName = key.getClass().getCanonicalName();
            if (canonicalName == null) {
                canonicalName = key.getClass().getSimpleName();
            }
            Intrinsics.checkNotNullExpressionValue(canonicalName, "key.javaClass.canonicalN… key.javaClass.simpleName");
            return canonicalName;
        }

        public Companion() {
        }
    }

    public RumScopeKey(@NotNull String id4, @NotNull String url, @NotNull String name) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = id4;
        this.url = url;
        this.name = name;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RumScopeKey)) {
            return false;
        }
        RumScopeKey rumScopeKey = (RumScopeKey) other;
        return Intrinsics.m123810e(this.id, rumScopeKey.id) && Intrinsics.m123810e(this.url, rumScopeKey.url) && Intrinsics.m123810e(this.name, rumScopeKey.name);
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.url.hashCode()) * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "RumScopeKey(id=" + this.id + ", url=" + this.url + ", name=" + this.name + ")";
    }
}
