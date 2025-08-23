package com.p063eg.clickstream.storage;

import du3.C23268a;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.p385io.CloseableKt;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;
import xv3.InterfaceC84103o0;

/* compiled from: FileStorage.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0018\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000*\u00020\u0001\"\b\b\u0001\u0010\u0003*\u00020\u0001\"\b\b\u0002\u0010\u0004*\u00020\u0001*\u00020\u0005H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"", "Ljava/io/Serializable;", "T", "K", "V", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
@DebugMetadata(m123674c = "com.eg.clickstream.storage.FileStorage$write$2$1", m123675f = "FileStorage.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes13.dex */
public final class FileStorage$write$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

    /* JADX INFO: Incorrect field signature: TT; */
    final /* synthetic */ Map $data;
    int label;
    final /* synthetic */ FileStorage<K, V> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Incorrect types in method signature: (Lcom/eg/clickstream/storage/FileStorage<TK;TV;>;TT;Lkotlin/coroutines/Continuation<-Lcom/eg/clickstream/storage/FileStorage$write$2$1;>;)V */
    public FileStorage$write$2$1(FileStorage fileStorage, Map map, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fileStorage;
        this.$data = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
        return new FileStorage$write$2$1(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(this.this$0.getCacheFile());
            Map map = this.$data;
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
                try {
                    objectOutputStream.writeObject(map);
                    Unit unit = Unit.f159932a;
                    CloseableKt.m123703a(objectOutputStream, null);
                    CloseableKt.m123703a(fileOutputStream, null);
                } finally {
                }
            } finally {
            }
        } catch (Exception e14) {
            C78546a.m246635e(e14, "Unexpected error while writing to a cache file", new Object[0]);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((FileStorage$write$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
