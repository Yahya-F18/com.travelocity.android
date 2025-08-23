package p764y4;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p309i4.C33623b;
import xv3.InterfaceC84103o0;

/* compiled from: ViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u001d\b\u0016\u0012\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0004\b\u0002\u0010\nB%\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0004\b\u0002\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u0003J\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0015*\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0014R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010%¨\u0006'"}, m122960d2 = {"Ly4/f;", "", "<init>", "()V", "Lxv3/o0;", "viewModelScope", "(Lxv3/o0;)V", "", "Ljava/lang/AutoCloseable;", "closeables", "([Ljava/lang/AutoCloseable;)V", "(Lxv3/o0;[Ljava/lang/AutoCloseable;)V", "", PhoneLaunchActivity.TAG, "", Element.JSON_PROPERTY_KEY, "closeable", "e", "(Ljava/lang/String;Ljava/lang/AutoCloseable;)V", "d", "(Ljava/lang/AutoCloseable;)V", "T", "h", "(Ljava/lang/String;)Ljava/lang/AutoCloseable;", "g", "Ly4/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly4/e;", "lock", "", "b", "Ljava/util/Map;", "keyToCloseables", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Set;", "", "Z", "isCleared", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y4.f */
/* loaded from: classes.dex */
public final class C84777f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C84776e lock;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, AutoCloseable> keyToCloseables;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Set<AutoCloseable> closeables;

    /* renamed from: d, reason: from kotlin metadata */
    public volatile boolean isCleared;

    public C84777f() {
        this.lock = new C84776e();
        this.keyToCloseables = new LinkedHashMap();
        this.closeables = new LinkedHashSet();
    }

    /* renamed from: d */
    public final void m266800d(@NotNull AutoCloseable closeable) {
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        if (this.isCleared) {
            m266803g(closeable);
            return;
        }
        synchronized (this.lock) {
            this.closeables.add(closeable);
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: e */
    public final void m266801e(@NotNull String key, @NotNull AutoCloseable closeable) {
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        if (this.isCleared) {
            m266803g(closeable);
            return;
        }
        synchronized (this.lock) {
            autoCloseable = (AutoCloseable) this.keyToCloseables.put(key, closeable);
        }
        m266803g(autoCloseable);
    }

    /* renamed from: f */
    public final void m266802f() {
        if (this.isCleared) {
            return;
        }
        this.isCleared = true;
        synchronized (this.lock) {
            try {
                Iterator it = this.keyToCloseables.values().iterator();
                while (it.hasNext()) {
                    m266803g((AutoCloseable) it.next());
                }
                Iterator it4 = this.closeables.iterator();
                while (it4.hasNext()) {
                    m266803g((AutoCloseable) it4.next());
                }
                this.closeables.clear();
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: g */
    public final void m266803g(AutoCloseable closeable) {
        if (closeable != null) {
            try {
                C33623b.m99792a(closeable);
            } catch (Exception e14) {
                throw new RuntimeException(e14);
            }
        }
    }

    /* renamed from: h */
    public final <T extends AutoCloseable> T m266804h(@NotNull String key) {
        T t14;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            t14 = (T) this.keyToCloseables.get(key);
        }
        return t14;
    }

    public C84777f(@NotNull InterfaceC84103o0 viewModelScope) {
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        this.lock = new C84776e();
        this.keyToCloseables = new LinkedHashMap();
        this.closeables = new LinkedHashSet();
        m266801e("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", C84773b.m266794a(viewModelScope));
    }

    public C84777f(@NotNull AutoCloseable... closeables) {
        Intrinsics.checkNotNullParameter(closeables, "closeables");
        this.lock = new C84776e();
        this.keyToCloseables = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.closeables = linkedHashSet;
        C41068k.m123545F(linkedHashSet, closeables);
    }

    public C84777f(@NotNull InterfaceC84103o0 viewModelScope, @NotNull AutoCloseable... closeables) {
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        Intrinsics.checkNotNullParameter(closeables, "closeables");
        this.lock = new C84776e();
        this.keyToCloseables = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.closeables = linkedHashSet;
        m266801e("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", C84773b.m266794a(viewModelScope));
        C41068k.m123545F(linkedHashSet, closeables);
    }
}
