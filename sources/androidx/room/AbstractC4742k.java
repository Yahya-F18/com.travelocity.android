package androidx.room;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p767y7.InterfaceC84915k;

/* compiled from: EntityInsertionAdapter.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u0016\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000H$¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\r\u001a\u00020\n2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0004\b\r\u0010\u0011J\u001b\u0010\r\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b\r\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u00182\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u0019\u001a\u00020\u00182\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0019\u0010\u001bJ#\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u001c\u0010\u001eJ#\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001f2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0004\b \u0010!J!\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017¢\u0006\u0004\b \u0010\"¨\u0006#"}, m122960d2 = {"Landroidx/room/k;", "T", "Landroidx/room/h0;", "Landroidx/room/x;", "database", "<init>", "(Landroidx/room/x;)V", "Ly7/k;", "statement", "entity", "", "bind", "(Ly7/k;Ljava/lang/Object;)V", "insert", "(Ljava/lang/Object;)V", "", "entities", "([Ljava/lang/Object;)V", "", "(Ljava/lang/Iterable;)V", "", "insertAndReturnId", "(Ljava/lang/Object;)J", "", "", "insertAndReturnIdsArray", "(Ljava/util/Collection;)[J", "([Ljava/lang/Object;)[J", "insertAndReturnIdsArrayBox", "(Ljava/util/Collection;)[Ljava/lang/Long;", "([Ljava/lang/Object;)[Ljava/lang/Long;", "", "insertAndReturnIdsList", "([Ljava/lang/Object;)Ljava/util/List;", "(Ljava/util/Collection;)Ljava/util/List;", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.room.k */
/* loaded from: classes12.dex */
public abstract class AbstractC4742k<T> extends AbstractC4737h0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4742k(@NotNull AbstractC4758x database) {
        super(database);
        Intrinsics.checkNotNullParameter(database, "database");
    }

    public abstract void bind(@NotNull InterfaceC84915k statement, T entity);

    public final void insert(T entity) {
        InterfaceC84915k interfaceC84915kAcquire = acquire();
        try {
            bind(interfaceC84915kAcquire, entity);
            interfaceC84915kAcquire.mo22703v0();
        } finally {
            release(interfaceC84915kAcquire);
        }
    }

    public final long insertAndReturnId(T entity) {
        InterfaceC84915k interfaceC84915kAcquire = acquire();
        try {
            bind(interfaceC84915kAcquire, entity);
            return interfaceC84915kAcquire.mo22703v0();
        } finally {
            release(interfaceC84915kAcquire);
        }
    }

    @NotNull
    public final long[] insertAndReturnIdsArray(@NotNull Collection<? extends T> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        InterfaceC84915k interfaceC84915kAcquire = acquire();
        try {
            long[] jArr = new long[entities.size()];
            int i14 = 0;
            for (T t14 : entities) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                bind(interfaceC84915kAcquire, t14);
                jArr[i14] = interfaceC84915kAcquire.mo22703v0();
                i14 = i15;
            }
            release(interfaceC84915kAcquire);
            return jArr;
        } catch (Throwable th4) {
            release(interfaceC84915kAcquire);
            throw th4;
        }
    }

    @NotNull
    public final Long[] insertAndReturnIdsArrayBox(@NotNull Collection<? extends T> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        InterfaceC84915k interfaceC84915kAcquire = acquire();
        Iterator<? extends T> it = entities.iterator();
        try {
            int size = entities.size();
            Long[] lArr = new Long[size];
            for (int i14 = 0; i14 < size; i14++) {
                bind(interfaceC84915kAcquire, it.next());
                lArr[i14] = Long.valueOf(interfaceC84915kAcquire.mo22703v0());
            }
            return lArr;
        } finally {
            release(interfaceC84915kAcquire);
        }
    }

    @NotNull
    public final List<Long> insertAndReturnIdsList(@NotNull T[] entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        InterfaceC84915k interfaceC84915kAcquire = acquire();
        try {
            List listM123516c = C41062e.m123516c();
            for (T t14 : entities) {
                bind(interfaceC84915kAcquire, t14);
                listM123516c.add(Long.valueOf(interfaceC84915kAcquire.mo22703v0()));
            }
            List<Long> listM123514a = C41062e.m123514a(listM123516c);
            release(interfaceC84915kAcquire);
            return listM123514a;
        } catch (Throwable th4) {
            release(interfaceC84915kAcquire);
            throw th4;
        }
    }

    public final void insert(@NotNull T[] entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        InterfaceC84915k interfaceC84915kAcquire = acquire();
        try {
            for (T t14 : entities) {
                bind(interfaceC84915kAcquire, t14);
                interfaceC84915kAcquire.mo22703v0();
            }
        } finally {
            release(interfaceC84915kAcquire);
        }
    }

    @NotNull
    public final long[] insertAndReturnIdsArray(@NotNull T[] entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        InterfaceC84915k interfaceC84915kAcquire = acquire();
        try {
            long[] jArr = new long[entities.length];
            int length = entities.length;
            int i14 = 0;
            int i15 = 0;
            while (i14 < length) {
                int i16 = i15 + 1;
                bind(interfaceC84915kAcquire, entities[i14]);
                jArr[i15] = interfaceC84915kAcquire.mo22703v0();
                i14++;
                i15 = i16;
            }
            return jArr;
        } finally {
            release(interfaceC84915kAcquire);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final Long[] insertAndReturnIdsArrayBox(@NotNull T[] entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        InterfaceC84915k interfaceC84915kAcquire = acquire();
        Iterator itM123776a = ArrayIteratorKt.m123776a(entities);
        try {
            int length = entities.length;
            Long[] lArr = new Long[length];
            for (int i14 = 0; i14 < length; i14++) {
                bind(interfaceC84915kAcquire, itM123776a.next());
                lArr[i14] = Long.valueOf(interfaceC84915kAcquire.mo22703v0());
            }
            return lArr;
        } finally {
            release(interfaceC84915kAcquire);
        }
    }

    @NotNull
    public final List<Long> insertAndReturnIdsList(@NotNull Collection<? extends T> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        InterfaceC84915k interfaceC84915kAcquire = acquire();
        try {
            List listM123516c = C41062e.m123516c();
            Iterator<T> it = entities.iterator();
            while (it.hasNext()) {
                bind(interfaceC84915kAcquire, it.next());
                listM123516c.add(Long.valueOf(interfaceC84915kAcquire.mo22703v0()));
            }
            List<Long> listM123514a = C41062e.m123514a(listM123516c);
            release(interfaceC84915kAcquire);
            return listM123514a;
        } catch (Throwable th4) {
            release(interfaceC84915kAcquire);
            throw th4;
        }
    }

    public final void insert(@NotNull Iterable<? extends T> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        InterfaceC84915k interfaceC84915kAcquire = acquire();
        try {
            Iterator<? extends T> it = entities.iterator();
            while (it.hasNext()) {
                bind(interfaceC84915kAcquire, it.next());
                interfaceC84915kAcquire.mo22703v0();
            }
        } finally {
            release(interfaceC84915kAcquire);
        }
    }
}
