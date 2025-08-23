package kotlin;

import android.annotation.SuppressLint;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.AbstractC33737j0;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigatorProvider.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\b\u0017\u0018\u0000 \u00102\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\b\u001a\u00028\u0000\"\f\b\u0000\u0010\u0005*\u0006\u0012\u0002\b\u00030\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00028\u0000\"\f\b\u0000\u0010\u0005*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\u00042\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u0004¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0012\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u0004H\u0017¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u00040\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R%\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u00040\u00188G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Li7/k0;", "", "<init>", "()V", "Li7/j0;", "T", "Ljava/lang/Class;", "navigatorClass", "d", "(Ljava/lang/Class;)Li7/j0;", "", "name", "e", "(Ljava/lang/String;)Li7/j0;", "Li7/u;", "navigator", "b", "(Li7/j0;)Li7/j0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Li7/j0;)Li7/j0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Map;", "_navigators", "", PhoneLaunchActivity.TAG, "()Ljava/util/Map;", "navigators", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
@SuppressLint({"TypeParameterUnusedInFormals"})
/* renamed from: i7.k0 */
/* loaded from: classes12.dex */
public class C33739k0 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    @NotNull
    public static final Map<Class<?>, String> f127418c = new LinkedHashMap();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, AbstractC33737j0<? extends C33752u>> _navigators = new LinkedHashMap();

    /* compiled from: NavigatorProvider.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\n0\tH\u0001¢\u0006\u0004\b\f\u0010\rR&\u0010\u000f\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Li7/k0$a;", "", "<init>", "()V", "", "name", "", "b", "(Ljava/lang/String;)Z", "Ljava/lang/Class;", "Li7/j0;", "navigatorClass", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Class;)Ljava/lang/String;", "", "annotationNames", "Ljava/util/Map;", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.k0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final String m100180a(@NotNull Class<? extends AbstractC33737j0<?>> navigatorClass) {
            Intrinsics.checkNotNullParameter(navigatorClass, "navigatorClass");
            String strValue = (String) C33739k0.f127418c.get(navigatorClass);
            if (strValue == null) {
                AbstractC33737j0.b bVar = (AbstractC33737j0.b) navigatorClass.getAnnotation(AbstractC33737j0.b.class);
                strValue = bVar != null ? bVar.value() : null;
                if (!m100181b(strValue)) {
                    throw new IllegalArgumentException(("No @Navigator.Name annotation found for " + navigatorClass.getSimpleName()).toString());
                }
                C33739k0.f127418c.put(navigatorClass, strValue);
            }
            Intrinsics.m123812g(strValue);
            return strValue;
        }

        /* renamed from: b */
        public final boolean m100181b(String name) {
            return name != null && name.length() > 0;
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final AbstractC33737j0<? extends C33752u> m100175b(@NotNull AbstractC33737j0<? extends C33752u> navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        return m100176c(INSTANCE.m100180a(navigator.getClass()), navigator);
    }

    /* renamed from: c */
    public AbstractC33737j0<? extends C33752u> m100176c(@NotNull String name, @NotNull AbstractC33737j0<? extends C33752u> navigator) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        if (!INSTANCE.m100181b(name)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        AbstractC33737j0<? extends C33752u> abstractC33737j0 = this._navigators.get(name);
        if (Intrinsics.m123810e(abstractC33737j0, navigator)) {
            return navigator;
        }
        boolean z14 = false;
        if (abstractC33737j0 != null && abstractC33737j0.getIsAttached()) {
            z14 = true;
        }
        if (z14) {
            throw new IllegalStateException(("Navigator " + navigator + " is replacing an already attached " + abstractC33737j0).toString());
        }
        if (!navigator.getIsAttached()) {
            return this._navigators.put(name, navigator);
        }
        throw new IllegalStateException(("Navigator " + navigator + " is already attached to another NavController").toString());
    }

    @NotNull
    /* renamed from: d */
    public final <T extends AbstractC33737j0<?>> T m100177d(@NotNull Class<T> navigatorClass) {
        Intrinsics.checkNotNullParameter(navigatorClass, "navigatorClass");
        return (T) mo100178e(INSTANCE.m100180a(navigatorClass));
    }

    @NotNull
    /* renamed from: e */
    public <T extends AbstractC33737j0<?>> T mo100178e(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!INSTANCE.m100181b(name)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        AbstractC33737j0<? extends C33752u> abstractC33737j0 = this._navigators.get(name);
        if (abstractC33737j0 != null) {
            return abstractC33737j0;
        }
        throw new IllegalStateException("Could not find Navigator with name \"" + name + "\". You must call NavController.addNavigator() for each navigation type.");
    }

    @NotNull
    /* renamed from: f */
    public final Map<String, AbstractC33737j0<? extends C33752u>> m100179f() {
        return C41077t.m123604x(this._navigators);
    }
}
