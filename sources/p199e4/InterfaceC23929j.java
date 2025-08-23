package p199e4;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: Serializer.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001b\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m122960d2 = {"Le4/j;", "T", "", "Ljava/io/InputStream;", "input", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/io/InputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "Ljava/io/OutputStream;", "output", "", "b", "(Ljava/lang/Object;Ljava/io/OutputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "defaultValue", "datastore-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: e4.j */
/* loaded from: classes.dex */
public interface InterfaceC23929j<T> {
    /* renamed from: a */
    T mo70365a();

    /* renamed from: b */
    Object mo70366b(T t14, @NotNull OutputStream outputStream, @NotNull Continuation<? super Unit> continuation);

    /* renamed from: c */
    Object mo70367c(@NotNull InputStream inputStream, @NotNull Continuation<? super T> continuation);
}
