package com.p063eg.clickstream.storage;

import du3.C23268a;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.HashMap;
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

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* compiled from: FileStorage.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Ljava/io/Serializable;", "K", "V", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Ljava/util/Map;"}, m122961k = 3, m122962mv = {1, 9, 0})
@DebugMetadata(m123674c = "com.eg.clickstream.storage.FileStorage$read$2$1", m123675f = "FileStorage.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes13.dex */
public final class FileStorage$read$2$1<K, V> extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Map<K, ? extends V>>, Object> {
    int label;
    final /* synthetic */ FileStorage<K, V> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileStorage$read$2$1(FileStorage<K, V> fileStorage, Continuation<? super FileStorage$read$2$1> continuation) {
        super(2, continuation);
        this.this$0 = fileStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
        return new FileStorage$read$2$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        try {
            if (this.this$0.getCacheFile().length() == 0) {
                return new HashMap();
            }
            FileInputStream fileInputStream = new FileInputStream(this.this$0.getCacheFile());
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
                try {
                    Object object = objectInputStream.readObject();
                    Map map = object instanceof Map ? (Map) object : null;
                    if (map == null) {
                        map = new HashMap();
                    }
                    CloseableKt.m123703a(objectInputStream, null);
                    CloseableKt.m123703a(fileInputStream, null);
                    return map;
                } finally {
                }
            } finally {
            }
        } catch (Exception e14) {
            C78546a.m246635e(e14, "Unexpected error while reading a cache file", new Object[0]);
            return new HashMap();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Map<K, ? extends V>> continuation) {
        return ((FileStorage$read$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
