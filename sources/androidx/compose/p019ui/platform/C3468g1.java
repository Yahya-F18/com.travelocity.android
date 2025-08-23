package androidx.compose.p019ui.platform;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import p723x0.InterfaceC81230h;

/* compiled from: DisposableSaveableStateRegistry.android.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00120\u0011H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/ui/platform/g1;", "Lx0/h;", "saveableStateRegistry", "Lkotlin/Function0;", "", "onDispose", "<init>", "(Lx0/h;Lkotlin/jvm/functions/Function0;)V", "", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Z", "", Element.JSON_PROPERTY_KEY, PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Ljava/lang/Object;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/Map;", "valueProvider", "Lx0/h$a;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lx0/h$a;", "d", "()V", "Lkotlin/jvm/functions/Function0;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.g1 */
/* loaded from: classes.dex */
public final class C3468g1 implements InterfaceC81230h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onDispose;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC81230h f19540b;

    public C3468g1(@NotNull InterfaceC81230h interfaceC81230h, @NotNull Function0<Unit> function0) {
        this.onDispose = function0;
        this.f19540b = interfaceC81230h;
    }

    @Override // p723x0.InterfaceC81230h
    /* renamed from: a */
    public boolean mo8094a(@NotNull Object value) {
        return this.f19540b.mo8094a(value);
    }

    @Override // p723x0.InterfaceC81230h
    @NotNull
    /* renamed from: b */
    public InterfaceC81230h.a mo8095b(@NotNull String key, @NotNull Function0<? extends Object> valueProvider) {
        return this.f19540b.mo8095b(key, valueProvider);
    }

    @Override // p723x0.InterfaceC81230h
    @NotNull
    /* renamed from: c */
    public Map<String, List<Object>> mo8096c() {
        return this.f19540b.mo8096c();
    }

    /* renamed from: d */
    public final void m15049d() {
        this.onDispose.invoke();
    }

    @Override // p723x0.InterfaceC81230h
    /* renamed from: f */
    public Object mo8099f(@NotNull String key) {
        return this.f19540b.mo8099f(key);
    }
}
