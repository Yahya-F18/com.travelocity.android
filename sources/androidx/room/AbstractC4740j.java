package androidx.room;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p767y7.InterfaceC84915k;

/* compiled from: EntityDeletionOrUpdateAdapter.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H$¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0015\u001a\u00020\u00102\u000e\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0017¢\u0006\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Landroidx/room/j;", "T", "Landroidx/room/h0;", "Landroidx/room/x;", "database", "<init>", "(Landroidx/room/x;)V", "", "createQuery", "()Ljava/lang/String;", "Ly7/k;", "statement", "entity", "", "bind", "(Ly7/k;Ljava/lang/Object;)V", "", "handle", "(Ljava/lang/Object;)I", "", "entities", "handleMultiple", "(Ljava/lang/Iterable;)I", "", "([Ljava/lang/Object;)I", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.room.j */
/* loaded from: classes12.dex */
public abstract class AbstractC4740j<T> extends AbstractC4737h0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4740j(@NotNull AbstractC4758x database) {
        super(database);
        Intrinsics.checkNotNullParameter(database, "database");
    }

    public abstract void bind(@NotNull InterfaceC84915k statement, T entity);

    @Override // androidx.room.AbstractC4737h0
    @NotNull
    public abstract String createQuery();

    public final int handle(T entity) {
        InterfaceC84915k interfaceC84915kAcquire = acquire();
        try {
            bind(interfaceC84915kAcquire, entity);
            return interfaceC84915kAcquire.mo22702q();
        } finally {
            release(interfaceC84915kAcquire);
        }
    }

    public final int handleMultiple(@NotNull Iterable<? extends T> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        InterfaceC84915k interfaceC84915kAcquire = acquire();
        try {
            Iterator<? extends T> it = entities.iterator();
            int iMo22702q = 0;
            while (it.hasNext()) {
                bind(interfaceC84915kAcquire, it.next());
                iMo22702q += interfaceC84915kAcquire.mo22702q();
            }
            return iMo22702q;
        } finally {
            release(interfaceC84915kAcquire);
        }
    }

    public final int handleMultiple(@NotNull T[] entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        InterfaceC84915k interfaceC84915kAcquire = acquire();
        try {
            int iMo22702q = 0;
            for (T t14 : entities) {
                bind(interfaceC84915kAcquire, t14);
                iMo22702q += interfaceC84915kAcquire.mo22702q();
            }
            return iMo22702q;
        } finally {
            release(interfaceC84915kAcquire);
        }
    }
}
