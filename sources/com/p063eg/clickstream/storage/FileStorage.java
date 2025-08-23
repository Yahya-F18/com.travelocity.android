package com.p063eg.clickstream.storage;

import android.content.Context;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileStorage.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ5\u0010\u000f\u001a\u00020\u000e\"\u0018\b\u0002\u0010\f*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b*\u00020\u00012\u0006\u0010\r\u001a\u00028\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bH\u0097@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, m122960d2 = {"Lcom/eg/clickstream/storage/FileStorage;", "Ljava/io/Serializable;", "K", "V", "Lcom/eg/clickstream/storage/Persistence;", "", "filename", "Landroid/content/Context;", "context", "<init>", "(Ljava/lang/String;Landroid/content/Context;)V", "", "T", "data", "", "write", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "Ljava/io/File;", "cacheFile$delegate", "Lkotlin/Lazy;", "getCacheFile", "()Ljava/io/File;", "cacheFile", "Liw3/a;", "fileMutex", "Liw3/a;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes13.dex */
public final class FileStorage<K extends Serializable, V extends Serializable> implements Persistence<K, V> {

    /* renamed from: cacheFile$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cacheFile;

    @NotNull
    private final InterfaceC35699a fileMutex;

    /* compiled from: FileStorage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.clickstream.storage.FileStorage", m123675f = "FileStorage.kt", m123676l = {90, 69}, m123677m = "clear")
    /* renamed from: com.eg.clickstream.storage.FileStorage$clear$1 */
    public static final class C90161 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ FileStorage<K, V> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C90161(FileStorage<K, V> fileStorage, Continuation<? super C90161> continuation) {
            super(continuation);
            this.this$0 = fileStorage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.clear(this);
        }
    }

    /* compiled from: FileStorage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.clickstream.storage.FileStorage", m123675f = "FileStorage.kt", m123676l = {90, 48}, m123677m = "read")
    /* renamed from: com.eg.clickstream.storage.FileStorage$read$1 */
    public static final class C90171 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ FileStorage<K, V> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C90171(FileStorage<K, V> fileStorage, Continuation<? super C90171> continuation) {
            super(continuation);
            this.this$0 = fileStorage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.read(this);
        }
    }

    /* compiled from: FileStorage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.clickstream.storage.FileStorage", m123675f = "FileStorage.kt", m123676l = {90, 30}, m123677m = "write")
    /* renamed from: com.eg.clickstream.storage.FileStorage$write$1 */
    public static final class C90181<T extends Map<K, ? extends V> & Serializable> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ FileStorage<K, V> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C90181(FileStorage<K, V> fileStorage, Continuation<? super C90181> continuation) {
            super(continuation);
            this.this$0 = fileStorage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.write(null, this);
        }
    }

    public FileStorage(@NotNull final String filename, @NotNull final Context context) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(context, "context");
        this.cacheFile = LazyKt__LazyJVMKt.m122956b(new Function0<File>() { // from class: com.eg.clickstream.storage.FileStorage$cacheFile$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final File invoke() throws IOException {
                File file = new File(context.getCacheDir(), filename);
                if (!file.exists()) {
                    file.createNewFile();
                }
                return file;
            }
        });
        this.fileMutex = C35705g.m106817b(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getCacheFile() {
        return (File) this.cacheFile.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.p063eg.clickstream.storage.Persistence
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object clear(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.p063eg.clickstream.storage.FileStorage.C90161
            if (r0 == 0) goto L13
            r0 = r8
            com.eg.clickstream.storage.FileStorage$clear$1 r0 = (com.p063eg.clickstream.storage.FileStorage.C90161) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.eg.clickstream.storage.FileStorage$clear$1 r0 = new com.eg.clickstream.storage.FileStorage$clear$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r7 = r0.L$0
            iw3.a r7 = (iw3.InterfaceC35699a) r7
            kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Throwable -> L31
            goto L72
        L31:
            r8 = move-exception
            goto L7e
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            java.lang.Object r7 = r0.L$1
            iw3.a r7 = (iw3.InterfaceC35699a) r7
            java.lang.Object r2 = r0.L$0
            com.eg.clickstream.storage.FileStorage r2 = (com.p063eg.clickstream.storage.FileStorage) r2
            kotlin.ResultKt.m122984b(r8)
            r8 = r7
            r7 = r2
            goto L5b
        L49:
            kotlin.ResultKt.m122984b(r8)
            iw3.a r8 = r7.fileMutex
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r2 = r8.mo106785d(r5, r0)
            if (r2 != r1) goto L5b
            goto L70
        L5b:
            xv3.k0 r2 = xv3.C84060e1.m264495b()     // Catch: java.lang.Throwable -> L7a
            com.eg.clickstream.storage.FileStorage$clear$2$1 r4 = new com.eg.clickstream.storage.FileStorage$clear$2$1     // Catch: java.lang.Throwable -> L7a
            r4.<init>(r7, r5)     // Catch: java.lang.Throwable -> L7a
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L7a
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L7a
            r0.label = r3     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r7 = xv3.C84078i.m264606g(r2, r4, r0)     // Catch: java.lang.Throwable -> L7a
            if (r7 != r1) goto L71
        L70:
            return r1
        L71:
            r7 = r8
        L72:
            kotlin.Unit r8 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L31
            r7.mo106786e(r5)
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        L7a:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L7e:
            r7.mo106786e(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.storage.FileStorage.clear(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.p063eg.clickstream.storage.Persistence
    @android.annotation.SuppressLint({"Unchecked Cast"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object read(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Map<K, ? extends V>> r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.p063eg.clickstream.storage.FileStorage.C90171
            if (r0 == 0) goto L13
            r0 = r8
            com.eg.clickstream.storage.FileStorage$read$1 r0 = (com.p063eg.clickstream.storage.FileStorage.C90171) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.eg.clickstream.storage.FileStorage$read$1 r0 = new com.eg.clickstream.storage.FileStorage$read$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r7 = r0.L$0
            iw3.a r7 = (iw3.InterfaceC35699a) r7
            kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Throwable -> L31
            goto L74
        L31:
            r8 = move-exception
            goto L7e
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            java.lang.Object r7 = r0.L$1
            iw3.a r7 = (iw3.InterfaceC35699a) r7
            java.lang.Object r2 = r0.L$0
            com.eg.clickstream.storage.FileStorage r2 = (com.p063eg.clickstream.storage.FileStorage) r2
            kotlin.ResultKt.m122984b(r8)
            r8 = r7
            r7 = r2
            goto L5b
        L49:
            kotlin.ResultKt.m122984b(r8)
            iw3.a r8 = r7.fileMutex
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r2 = r8.mo106785d(r5, r0)
            if (r2 != r1) goto L5b
            goto L70
        L5b:
            xv3.k0 r2 = xv3.C84060e1.m264495b()     // Catch: java.lang.Throwable -> L7a
            com.eg.clickstream.storage.FileStorage$read$2$1 r4 = new com.eg.clickstream.storage.FileStorage$read$2$1     // Catch: java.lang.Throwable -> L7a
            r4.<init>(r7, r5)     // Catch: java.lang.Throwable -> L7a
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L7a
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L7a
            r0.label = r3     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r7 = xv3.C84078i.m264606g(r2, r4, r0)     // Catch: java.lang.Throwable -> L7a
            if (r7 != r1) goto L71
        L70:
            return r1
        L71:
            r6 = r8
            r8 = r7
            r7 = r6
        L74:
            java.util.Map r8 = (java.util.Map) r8     // Catch: java.lang.Throwable -> L31
            r7.mo106786e(r5)
            return r8
        L7a:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L7e:
            r7.mo106786e(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.storage.FileStorage.read(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Incorrect types in method signature: <T::Ljava/util/Map<TK;+TV;>;:Ljava/io/Serializable;>(TT;Lkotlin/coroutines/Continuation<-Lkotlin/Unit;>;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.p063eg.clickstream.storage.Persistence
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object write(@org.jetbrains.annotations.NotNull java.util.Map r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.p063eg.clickstream.storage.FileStorage.C90181
            if (r0 == 0) goto L13
            r0 = r8
            com.eg.clickstream.storage.FileStorage$write$1 r0 = (com.p063eg.clickstream.storage.FileStorage.C90181) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.eg.clickstream.storage.FileStorage$write$1 r0 = new com.eg.clickstream.storage.FileStorage$write$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.L$0
            iw3.a r6 = (iw3.InterfaceC35699a) r6
            kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Throwable -> L31
            goto L7a
        L31:
            r7 = move-exception
            goto L84
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            java.lang.Object r6 = r0.L$2
            iw3.a r6 = (iw3.InterfaceC35699a) r6
            java.lang.Object r7 = r0.L$1
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r2 = r0.L$0
            com.eg.clickstream.storage.FileStorage r2 = (com.p063eg.clickstream.storage.FileStorage) r2
            kotlin.ResultKt.m122984b(r8)
            r8 = r6
            r6 = r2
            goto L61
        L4d:
            kotlin.ResultKt.m122984b(r8)
            iw3.a r8 = r6.fileMutex
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r2 = r8.mo106785d(r5, r0)
            if (r2 != r1) goto L61
            goto L78
        L61:
            xv3.k0 r2 = xv3.C84060e1.m264495b()     // Catch: java.lang.Throwable -> L82
            com.eg.clickstream.storage.FileStorage$write$2$1 r4 = new com.eg.clickstream.storage.FileStorage$write$2$1     // Catch: java.lang.Throwable -> L82
            r4.<init>(r6, r7, r5)     // Catch: java.lang.Throwable -> L82
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L82
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L82
            r0.L$2 = r5     // Catch: java.lang.Throwable -> L82
            r0.label = r3     // Catch: java.lang.Throwable -> L82
            java.lang.Object r6 = xv3.C84078i.m264606g(r2, r4, r0)     // Catch: java.lang.Throwable -> L82
            if (r6 != r1) goto L79
        L78:
            return r1
        L79:
            r6 = r8
        L7a:
            kotlin.Unit r7 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L31
            r6.mo106786e(r5)
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        L82:
            r7 = move-exception
            r6 = r8
        L84:
            r6.mo106786e(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.storage.FileStorage.write(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
