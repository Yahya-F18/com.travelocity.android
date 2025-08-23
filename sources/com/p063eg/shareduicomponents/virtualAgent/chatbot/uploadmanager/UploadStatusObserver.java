package com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UploadStatusObserver.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "", "", "id", "Law3/e0;", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus;", "uploadStatusFlow", "<init>", "(Ljava/lang/String;Law3/e0;)V", "component1", "()Ljava/lang/String;", "component2", "()Law3/e0;", "copy", "(Ljava/lang/String;Law3/e0;)Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Law3/e0;", "getUploadStatusFlow", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class UploadStatusObserver {
    public static final int $stable = 8;

    @NotNull
    private final String id;

    @NotNull
    private final InterfaceC5597e0<UploadStatus> uploadStatusFlow;

    /* JADX WARN: Multi-variable type inference failed */
    public UploadStatusObserver() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UploadStatusObserver copy$default(UploadStatusObserver uploadStatusObserver, String str, InterfaceC5597e0 interfaceC5597e0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = uploadStatusObserver.id;
        }
        if ((i14 & 2) != 0) {
            interfaceC5597e0 = uploadStatusObserver.uploadStatusFlow;
        }
        return uploadStatusObserver.copy(str, interfaceC5597e0);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final InterfaceC5597e0<UploadStatus> component2() {
        return this.uploadStatusFlow;
    }

    @NotNull
    public final UploadStatusObserver copy(@NotNull String id4, @NotNull InterfaceC5597e0<UploadStatus> uploadStatusFlow) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(uploadStatusFlow, "uploadStatusFlow");
        return new UploadStatusObserver(id4, uploadStatusFlow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadStatusObserver)) {
            return false;
        }
        UploadStatusObserver uploadStatusObserver = (UploadStatusObserver) other;
        return Intrinsics.m123810e(this.id, uploadStatusObserver.id) && Intrinsics.m123810e(this.uploadStatusFlow, uploadStatusObserver.uploadStatusFlow);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final InterfaceC5597e0<UploadStatus> getUploadStatusFlow() {
        return this.uploadStatusFlow;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.uploadStatusFlow.hashCode();
    }

    @NotNull
    public String toString() {
        return "UploadStatusObserver(id=" + this.id + ", uploadStatusFlow=" + this.uploadStatusFlow + ")";
    }

    public UploadStatusObserver(@NotNull String id4, @NotNull InterfaceC5597e0<UploadStatus> uploadStatusFlow) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(uploadStatusFlow, "uploadStatusFlow");
        this.id = id4;
        this.uploadStatusFlow = uploadStatusFlow;
    }

    public /* synthetic */ UploadStatusObserver(String str, InterfaceC5597e0 interfaceC5597e0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "-1" : str, (i14 & 2) != 0 ? C5629u0.m25784a(UploadStatus.Uploading.INSTANCE) : interfaceC5597e0);
    }
}
