package bh0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gf0.InterfaceC29784b;
import java.util.UUID;
import jg0.DataStoreContent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumAnonymousIdentifierManager.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lbh0/b;", "Lgf0/b;", "Ljava/util/UUID;", "Lkotlin/Function1;", "", "onFinished", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Ljg0/a;", "dataStoreContent", "b", "(Ljg0/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Lkotlin/jvm/functions/Function1;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: bh0.b */
/* loaded from: classes17.dex */
public final class C6529b implements InterfaceC29784b<UUID> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<UUID, Unit> onFinished;

    /* JADX WARN: Multi-variable type inference failed */
    public C6529b(@NotNull Function1<? super UUID, Unit> onFinished) {
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        this.onFinished = onFinished;
    }

    @Override // gf0.InterfaceC29784b
    /* renamed from: a */
    public void mo28428a() {
        this.onFinished.invoke(null);
    }

    @Override // gf0.InterfaceC29784b
    /* renamed from: b */
    public void mo28429b(DataStoreContent<UUID> dataStoreContent) {
        this.onFinished.invoke(dataStoreContent != null ? dataStoreContent.m109295a() : null);
    }
}
