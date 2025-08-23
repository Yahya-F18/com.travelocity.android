package p659v1;

import androidx.compose.p019ui.platform.C3535u1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import io.ably.lib.transport.Defaults;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: SemanticsConfiguration.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u001a\u0012\u0016\u0012\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0002B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f¢\u0006\u0004\b\u0010\u0010\u000fJ(\u0010\u0012\u001a\u001a\u0012\u0016\u0012\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0011H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J,\u0010\u0016\u001a\u00020\u0015\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0014\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u0019\u001a\u00020\u0018\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0000H\u0000¢\u0006\u0004\b!\u0010\u001fJ\r\u0010\"\u001a\u00020\u0000¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,R&\u00100\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00106\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u001c\"\u0004\b4\u00105R\"\u0010:\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u0010\u001c\"\u0004\b9\u00105¨\u0006;"}, m122960d2 = {"Lv1/k;", "Lv1/w;", "", "", "Lv1/v;", "", "<init>", "()V", "T", Element.JSON_PROPERTY_KEY, "p", "(Lv1/v;)Ljava/lang/Object;", "Lkotlin/Function0;", "defaultValue", "q", "(Lv1/v;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "s", "", "iterator", "()Ljava/util/Iterator;", "value", "", "b", "(Lv1/v;Ljava/lang/Object;)V", "", "k", "(Lv1/v;)Z", "n", "()Z", "child", Defaults.ABLY_VERSION_PARAM, "(Lv1/k;)V", "peer", "j", "o", "()Lv1/k;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "d", "Ljava/util/Map;", "props", "e", "Z", "u", "y", "(Z)V", "isMergingSemanticsOfDescendants", PhoneLaunchActivity.TAG, "t", "w", "isClearingSemantics", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v1.k */
/* loaded from: classes.dex */
public final class C77026k implements InterfaceC77038w, Iterable<Map.Entry<? extends C77037v<?>, ? extends Object>>, KMappedMarker {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<C77037v<?>, Object> props = new LinkedHashMap();

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isMergingSemanticsOfDescendants;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isClearingSemantics;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p659v1.InterfaceC77038w
    /* renamed from: b */
    public <T> void mo241479b(@NotNull C77037v<T> key, T value) {
        if (!(value instanceof AccessibilityAction) || !m241481k(key)) {
            this.props.put(key, value);
            return;
        }
        Object obj = this.props.get(key);
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        AccessibilityAction accessibilityAction = (AccessibilityAction) obj;
        Map<C77037v<?>, Object> map = this.props;
        AccessibilityAction accessibilityAction2 = (AccessibilityAction) value;
        String label = accessibilityAction2.getLabel();
        if (label == null) {
            label = accessibilityAction.getLabel();
        }
        Function functionM241403a = accessibilityAction2.m241403a();
        if (functionM241403a == null) {
            functionM241403a = accessibilityAction.m241403a();
        }
        map.put(key, new AccessibilityAction(label, functionM241403a));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C77026k)) {
            return false;
        }
        C77026k c77026k = (C77026k) other;
        return Intrinsics.m123810e(this.props, c77026k.props) && this.isMergingSemanticsOfDescendants == c77026k.isMergingSemanticsOfDescendants && this.isClearingSemantics == c77026k.isClearingSemantics;
    }

    public int hashCode() {
        return (((this.props.hashCode() * 31) + Boolean.hashCode(this.isMergingSemanticsOfDescendants)) * 31) + Boolean.hashCode(this.isClearingSemantics);
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Map.Entry<? extends C77037v<?>, ? extends Object>> iterator() {
        return this.props.entrySet().iterator();
    }

    /* renamed from: j */
    public final void m241480j(@NotNull C77026k peer) {
        if (peer.isMergingSemanticsOfDescendants) {
            this.isMergingSemanticsOfDescendants = true;
        }
        if (peer.isClearingSemantics) {
            this.isClearingSemantics = true;
        }
        for (Map.Entry<C77037v<?>, Object> entry : peer.props.entrySet()) {
            C77037v<?> key = entry.getKey();
            Object value = entry.getValue();
            if (!this.props.containsKey(key)) {
                this.props.put(key, value);
            } else if (value instanceof AccessibilityAction) {
                Object obj = this.props.get(key);
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                AccessibilityAction accessibilityAction = (AccessibilityAction) obj;
                Map<C77037v<?>, Object> map = this.props;
                String label = accessibilityAction.getLabel();
                if (label == null) {
                    label = ((AccessibilityAction) value).getLabel();
                }
                Function functionM241403a = accessibilityAction.m241403a();
                if (functionM241403a == null) {
                    functionM241403a = ((AccessibilityAction) value).m241403a();
                }
                map.put(key, new AccessibilityAction(label, functionM241403a));
            }
        }
    }

    /* renamed from: k */
    public final <T> boolean m241481k(@NotNull C77037v<T> key) {
        return this.props.containsKey(key);
    }

    /* renamed from: n */
    public final boolean m241482n() {
        Set<C77037v<?>> setKeySet = this.props.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return false;
        }
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            if (((C77037v) it.next()).getIsImportantForAccessibility()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: o */
    public final C77026k m241483o() {
        C77026k c77026k = new C77026k();
        c77026k.isMergingSemanticsOfDescendants = this.isMergingSemanticsOfDescendants;
        c77026k.isClearingSemantics = this.isClearingSemantics;
        c77026k.props.putAll(this.props);
        return c77026k;
    }

    /* renamed from: p */
    public final <T> T m241484p(@NotNull C77037v<T> key) {
        T t14 = (T) this.props.get(key);
        if (t14 != null) {
            return t14;
        }
        throw new IllegalStateException("Key not present: " + key + " - consider getOrElse or getOrNull");
    }

    /* renamed from: q */
    public final <T> T m241485q(@NotNull C77037v<T> key, @NotNull Function0<? extends T> defaultValue) {
        T t14 = (T) this.props.get(key);
        return t14 == null ? defaultValue.invoke() : t14;
    }

    /* renamed from: s */
    public final <T> T m241486s(@NotNull C77037v<T> key, @NotNull Function0<? extends T> defaultValue) {
        T t14 = (T) this.props.get(key);
        return t14 == null ? defaultValue.invoke() : t14;
    }

    /* renamed from: t, reason: from getter */
    public final boolean getIsClearingSemantics() {
        return this.isClearingSemantics;
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        String str = "";
        if (this.isMergingSemanticsOfDescendants) {
            sb4.append("");
            sb4.append("mergeDescendants=true");
            str = ", ";
        }
        if (this.isClearingSemantics) {
            sb4.append(str);
            sb4.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry<C77037v<?>, Object> entry : this.props.entrySet()) {
            C77037v<?> key = entry.getKey();
            Object value = entry.getValue();
            sb4.append(str);
            sb4.append(key.getName());
            sb4.append(" : ");
            sb4.append(value);
            str = ", ";
        }
        return C3535u1.m15225a(this, null) + "{ " + ((Object) sb4) + " }";
    }

    /* renamed from: u, reason: from getter */
    public final boolean getIsMergingSemanticsOfDescendants() {
        return this.isMergingSemanticsOfDescendants;
    }

    /* renamed from: v */
    public final void m241489v(@NotNull C77026k child) {
        for (Map.Entry<C77037v<?>, Object> entry : child.props.entrySet()) {
            C77037v<?> key = entry.getKey();
            Object value = entry.getValue();
            Object obj = this.props.get(key);
            Intrinsics.m123813h(key, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
            Object objM241681c = key.m241681c(obj, value);
            if (objM241681c != null) {
                this.props.put(key, objM241681c);
            }
        }
    }

    /* renamed from: w */
    public final void m241490w(boolean z14) {
        this.isClearingSemantics = z14;
    }

    /* renamed from: y */
    public final void m241491y(boolean z14) {
        this.isMergingSemanticsOfDescendants = z14;
    }
}
