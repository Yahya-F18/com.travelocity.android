package com.expedia.communications.data.model;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterError.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/communications/data/model/CommunicationCenterError;", "", "NotEnoughDataError", "BackEndError", "GenericError", "Lcom/expedia/communications/data/model/CommunicationCenterError$BackEndError;", "Lcom/expedia/communications/data/model/CommunicationCenterError$GenericError;", "Lcom/expedia/communications/data/model/CommunicationCenterError$NotEnoughDataError;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CommunicationCenterError {

    /* compiled from: CommunicationCenterError.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/communications/data/model/CommunicationCenterError$BackEndError;", "Lcom/expedia/communications/data/model/CommunicationCenterError;", GrowthMobileProviderImpl.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class BackEndError implements CommunicationCenterError {
        public static final int $stable = 0;

        @NotNull
        private final String message;

        public BackEndError(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public static /* synthetic */ BackEndError copy$default(BackEndError backEndError, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = backEndError.message;
            }
            return backEndError.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final BackEndError copy(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new BackEndError(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BackEndError) && Intrinsics.m123810e(this.message, ((BackEndError) other).message);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "BackEndError(message=" + this.message + ")";
        }
    }

    /* compiled from: CommunicationCenterError.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/communications/data/model/CommunicationCenterError$GenericError;", "Lcom/expedia/communications/data/model/CommunicationCenterError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class GenericError implements CommunicationCenterError {
        public static final int $stable = 0;

        @NotNull
        public static final GenericError INSTANCE = new GenericError();

        private GenericError() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof GenericError);
        }

        public int hashCode() {
            return -1118709981;
        }

        @NotNull
        public String toString() {
            return "GenericError";
        }
    }

    /* compiled from: CommunicationCenterError.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/communications/data/model/CommunicationCenterError$NotEnoughDataError;", "Lcom/expedia/communications/data/model/CommunicationCenterError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NotEnoughDataError implements CommunicationCenterError {
        public static final int $stable = 0;

        @NotNull
        public static final NotEnoughDataError INSTANCE = new NotEnoughDataError();

        private NotEnoughDataError() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotEnoughDataError);
        }

        public int hashCode() {
            return 2126409933;
        }

        @NotNull
        public String toString() {
            return "NotEnoughDataError";
        }
    }
}
