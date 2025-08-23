package com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager;

import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59869c;
import vx2.C78532p0;

/* compiled from: UploadStatus.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0010\u0011\u0012\u0013\u0014B%\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0005\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus;", "", "", "iconID", "status", "Lpc3/c;", "theme", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lpc3/c;)V", "Ljava/lang/String;", "getIconID", "()Ljava/lang/String;", "getStatus", "Lpc3/c;", "getTheme", "()Lpc3/c;", "Failed", "FileSizeExceeded", "Completed", "Uploading", "NoInternet", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus$Completed;", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus$Failed;", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus$FileSizeExceeded;", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus$NoInternet;", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus$Uploading;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public abstract class UploadStatus {
    public static final int $stable = 0;
    private final String iconID;
    private final String status;

    @NotNull
    private final EnumC59869c theme;

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus$Completed;", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus;", ReqResponseLog.KEY_RESPONSE, "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadResponse;", "<init>", "(Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadResponse;)V", "getResponse", "()Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Completed extends UploadStatus {
        public static final int $stable = 0;
        private final UploadResponse response;

        public Completed(UploadResponse uploadResponse) {
            super("check_circle", C78532p0.f321752a.m246575G(), EnumC59869c.f237995f, null);
            this.response = uploadResponse;
        }

        public static /* synthetic */ Completed copy$default(Completed completed, UploadResponse uploadResponse, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                uploadResponse = completed.response;
            }
            return completed.copy(uploadResponse);
        }

        /* renamed from: component1, reason: from getter */
        public final UploadResponse getResponse() {
            return this.response;
        }

        @NotNull
        public final Completed copy(UploadResponse response) {
            return new Completed(response);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Completed) && Intrinsics.m123810e(this.response, ((Completed) other).response);
        }

        public final UploadResponse getResponse() {
            return this.response;
        }

        public int hashCode() {
            UploadResponse uploadResponse = this.response;
            if (uploadResponse == null) {
                return 0;
            }
            return uploadResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "Completed(response=" + this.response + ")";
        }
    }

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus$Failed;", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus;", "<init>", "()V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Failed extends UploadStatus {
        public static final int $stable = 0;

        @NotNull
        public static final Failed INSTANCE = new Failed();

        private Failed() {
            super("error", C78532p0.f321752a.m246570B(), EnumC59869c.f237996g, null);
        }
    }

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus$FileSizeExceeded;", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus;", "<init>", "()V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class FileSizeExceeded extends UploadStatus {
        public static final int $stable = 0;

        @NotNull
        public static final FileSizeExceeded INSTANCE = new FileSizeExceeded();

        private FileSizeExceeded() {
            super("error", C78532p0.f321752a.m246571C(25), EnumC59869c.f237996g, null);
        }
    }

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus$NoInternet;", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus;", "<init>", "()V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class NoInternet extends UploadStatus {
        public static final int $stable = 0;

        @NotNull
        public static final NoInternet INSTANCE = new NoInternet();

        private NoInternet() {
            super("error", C78532p0.f321752a.m246570B(), EnumC59869c.f237996g, null);
        }
    }

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus$Uploading;", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus;", "<init>", "()V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Uploading extends UploadStatus {
        public static final int $stable = 0;

        @NotNull
        public static final Uploading INSTANCE = new Uploading();

        /* JADX WARN: Multi-variable type inference failed */
        private Uploading() {
            super(null, C78532p0.f321752a.m246574F(), EnumC59869c.f237997h, 0 == true ? 1 : 0);
        }
    }

    public /* synthetic */ UploadStatus(String str, String str2, EnumC59869c enumC59869c, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, enumC59869c);
    }

    public final String getIconID() {
        return this.iconID;
    }

    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final EnumC59869c getTheme() {
        return this.theme;
    }

    private UploadStatus(String str, String str2, EnumC59869c enumC59869c) {
        this.iconID = str;
        this.status = str2;
        this.theme = enumC59869c;
    }
}
