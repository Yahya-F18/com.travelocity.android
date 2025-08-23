package yf0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ff0.RawBatchEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import yh0.InterfaceC85432a;

/* compiled from: EncryptedBatchReaderWriter.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0012B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lyf0/d;", "Lyf0/c;", "Lyh0/a;", "encryption", "delegate", "Lbf0/a;", "internalLogger", "<init>", "(Lyh0/a;Lyf0/c;Lbf0/a;)V", "Ljava/io/File;", "file", "Lff0/f;", "data", "", "append", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/io/File;Lff0/f;Z)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)Ljava/util/List;", "Lyf0/c;", "getDelegate$dd_sdk_android_core_release", "()Lyf0/c;", "d", "Lbf0/a;", "e", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yf0.d */
/* loaded from: classes17.dex */
public final class C85330d implements InterfaceC85329c {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC85329c delegate;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    public C85330d(@NotNull InterfaceC85432a encryption, @NotNull InterfaceC85329c delegate, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(encryption, "encryption");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.delegate = delegate;
        this.internalLogger = internalLogger;
    }

    @Override // yf0.InterfaceC85328b
    @NotNull
    /* renamed from: a */
    public List<RawBatchEvent> mo268142a(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        List<RawBatchEvent> listMo268142a = this.delegate.mo268142a(file);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listMo268142a, 10));
        for (RawBatchEvent rawBatchEvent : listMo268142a) {
            if (!(rawBatchEvent.getData().length == 0)) {
                rawBatchEvent.getData();
                throw null;
            }
            byte[] data = rawBatchEvent.getData();
            if (!(rawBatchEvent.getMetadata().length == 0)) {
                rawBatchEvent.getMetadata();
                throw null;
            }
            arrayList.add(new RawBatchEvent(data, rawBatchEvent.getMetadata()));
        }
        return arrayList;
    }

    @Override // wf0.InterfaceC79371h
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo250171b(@NotNull File file, @NotNull RawBatchEvent data, boolean append) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(data, "data");
        data.getData();
        throw null;
    }
}
