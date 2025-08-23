package com.p063eg.clickstream.storage;

import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: Persistence.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004J\u0011\u0010\u0005\u001a\u00020\u0006H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J3\u0010\n\u001a\u00020\u0006\"\u0018\b\u0002\u0010\u000b*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t*\u00020\u00022\u0006\u0010\f\u001a\u0002H\u000bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m122960d2 = {"Lcom/eg/clickstream/storage/Persistence;", "K", "Ljava/io/Serializable;", "V", "", "clear", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "", "write", "T", "data", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public interface Persistence<K extends Serializable, V extends Serializable> {
    Object clear(@NotNull Continuation<? super Unit> continuation);

    Object read(@NotNull Continuation<? super Map<K, ? extends V>> continuation);

    /* JADX WARN: Incorrect types in method signature: <T::Ljava/util/Map<TK;+TV;>;:Ljava/io/Serializable;>(TT;Lkotlin/coroutines/Continuation<-Lkotlin/Unit;>;)Ljava/lang/Object; */
    Object write(@NotNull Map map, @NotNull Continuation continuation);
}
