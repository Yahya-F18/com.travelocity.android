package p606t0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p627u0.C74600c;

/* compiled from: PersistentOrderedSet.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\nR\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lt0/a;", "", "previous", "next", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "()V", "(Ljava/lang/Object;)V", "newNext", "e", "(Ljava/lang/Object;)Lt0/a;", "newPrevious", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "()Z", "hasNext", "hasPrevious", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: t0.a */
/* loaded from: classes.dex */
public final class C71250a {

    /* renamed from: a, reason: from kotlin metadata */
    public final Object previous;

    /* renamed from: b, reason: from kotlin metadata */
    public final Object next;

    public C71250a(Object obj, Object obj2) {
        this.previous = obj;
        this.next = obj2;
    }

    /* renamed from: a */
    public final boolean m222902a() {
        return this.next != C74600c.f301651a;
    }

    /* renamed from: b */
    public final boolean m222903b() {
        return this.previous != C74600c.f301651a;
    }

    /* renamed from: c, reason: from getter */
    public final Object getNext() {
        return this.next;
    }

    /* renamed from: d, reason: from getter */
    public final Object getPrevious() {
        return this.previous;
    }

    @NotNull
    /* renamed from: e */
    public final C71250a m222906e(Object newNext) {
        return new C71250a(this.previous, newNext);
    }

    @NotNull
    /* renamed from: f */
    public final C71250a m222907f(Object newPrevious) {
        return new C71250a(newPrevious, this.next);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C71250a() {
        C74600c c74600c = C74600c.f301651a;
        this(c74600c, c74600c);
    }

    public C71250a(Object obj) {
        this(obj, C74600c.f301651a);
    }
}
