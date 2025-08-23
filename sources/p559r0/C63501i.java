package p559r0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;

/* compiled from: AbstractListIterator.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\u0003\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lr0/i;", "E", "Lr0/a;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Ljava/lang/Object;I)V", "next", "()Ljava/lang/Object;", "previous", PhoneLaunchActivity.TAG, "Ljava/lang/Object;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: r0.i */
/* loaded from: classes.dex */
public final class C63501i<E> extends AbstractC63493a<E> {

    /* renamed from: f, reason: from kotlin metadata */
    public final E element;

    public C63501i(E e14, int i14) {
        super(i14, 1);
        this.element = e14;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public E next() {
        m197666a();
        m197670g(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() + 1);
        return this.element;
    }

    @Override // java.util.ListIterator
    public E previous() {
        m197667d();
        m197670g(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() - 1);
        return this.element;
    }
}
