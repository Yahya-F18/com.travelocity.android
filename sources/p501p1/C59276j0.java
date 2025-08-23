package p501p1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;

/* compiled from: MutableVectorWithMutationTracking.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\r\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\fH\u0086\u0002¢\u0006\u0004\b\u0016\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lp1/j0;", "T", "", "Lp0/b;", "vector", "Lkotlin/Function0;", "", "onVectorMutated", "<init>", "(Lp0/b;Lkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, ModuleResponse.JSON_PROPERTY_ELEMENT, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILjava/lang/Object;)V", "g", "(I)Ljava/lang/Object;", "", "b", "()Ljava/util/List;", "d", "Lp0/b;", PhoneLaunchActivity.TAG, "()Lp0/b;", "Lkotlin/jvm/functions/Function0;", "getOnVectorMutated", "()Lkotlin/jvm/functions/Function0;", "e", "()I", "size", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.j0 */
/* loaded from: classes.dex */
public final class C59276j0<T> {

    /* renamed from: c */
    public static final int f235550c = C59138b.f235149g;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C59138b<T> vector;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onVectorMutated;

    public C59276j0(@NotNull C59138b<T> c59138b, @NotNull Function0<Unit> function0) {
        this.vector = c59138b;
        this.onVectorMutated = function0;
    }

    /* renamed from: a */
    public final void m185287a(int index, T element) {
        this.vector.m185066b(index, element);
        this.onVectorMutated.invoke();
    }

    @NotNull
    /* renamed from: b */
    public final List<T> m185288b() {
        return this.vector.m185072j();
    }

    /* renamed from: c */
    public final void m185289c() {
        this.vector.m185073k();
        this.onVectorMutated.invoke();
    }

    /* renamed from: d */
    public final T m185290d(int index) {
        return this.vector.m185078p()[index];
    }

    /* renamed from: e */
    public final int m185291e() {
        return this.vector.getSize();
    }

    @NotNull
    /* renamed from: f */
    public final C59138b<T> m185292f() {
        return this.vector;
    }

    /* renamed from: g */
    public final T m185293g(int index) {
        T tM185087y = this.vector.m185087y(index);
        this.onVectorMutated.invoke();
        return tM185087y;
    }
}
