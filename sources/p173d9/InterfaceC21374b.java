package p173d9;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: QueryResult.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u0006*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0006\u0007R\u0014\u0010\u0005\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0001\u0001\b¨\u0006\t"}, m122960d2 = {"Ld9/b;", "T", "", "getValue", "()Ljava/lang/Object;", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Ld9/b$b;", "runtime"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: d9.b */
/* loaded from: classes12.dex */
public interface InterfaceC21374b<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f73700a;

    /* compiled from: QueryResult.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000b"}, m122960d2 = {"Ld9/b$a;", "", "<init>", "()V", "Ld9/b$b;", "", "b", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "Unit", "runtime"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: d9.b$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f73700a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Object Unit = b.m62743b(Unit.f159932a);

        @NotNull
        /* renamed from: a */
        public final Object m62741a() {
            return Unit;
        }
    }

    T getValue();

    /* compiled from: QueryResult.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00028\u0001¨\u0006\u0014"}, m122960d2 = {"Ld9/b$b;", "T", "Ld9/b;", "value", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "e", "(Ljava/lang/Object;)Ljava/lang/String;", "", "d", "(Ljava/lang/Object;)I", "", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Ljava/lang/Object;", "getValue", "()Ljava/lang/Object;", "runtime"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @JvmInline
    /* renamed from: d9.b$b */
    public static final class b<T> implements InterfaceC21374b<T> {

        /* renamed from: b, reason: from kotlin metadata */
        public final T value;

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ b(Object obj) {
            this.value = obj;
        }

        /* renamed from: a */
        public static final /* synthetic */ b m62742a(Object obj) {
            return new b(obj);
        }

        /* renamed from: c */
        public static boolean m62744c(Object obj, Object obj2) {
            return (obj2 instanceof b) && Intrinsics.m123810e(obj, ((b) obj2).getValue());
        }

        /* renamed from: d */
        public static int m62745d(Object obj) {
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        /* renamed from: e */
        public static String m62746e(Object obj) {
            return "Value(value=" + obj + ')';
        }

        public boolean equals(Object obj) {
            return m62744c(this.value, obj);
        }

        /* renamed from: f, reason: from getter */
        public final /* synthetic */ Object getValue() {
            return this.value;
        }

        @Override // p173d9.InterfaceC21374b
        public T getValue() {
            return this.value;
        }

        public int hashCode() {
            return m62745d(this.value);
        }

        public String toString() {
            return m62746e(this.value);
        }

        @NotNull
        /* renamed from: b */
        public static <T> Object m62743b(T t14) {
            return t14;
        }
    }
}
