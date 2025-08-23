package com.expedia.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalStateError.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/data/UniversalStateError;", "", "<init>", "()V", "NoConnectionError", "ServerError", "Lcom/expedia/data/UniversalStateError$NoConnectionError;", "Lcom/expedia/data/UniversalStateError$ServerError;", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class UniversalStateError {
    public static final int $stable = 0;

    /* compiled from: UniversalStateError.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/data/UniversalStateError$NoConnectionError;", "Lcom/expedia/data/UniversalStateError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NoConnectionError extends UniversalStateError {
        public static final int $stable = 0;

        @NotNull
        public static final NoConnectionError INSTANCE = new NoConnectionError();

        private NoConnectionError() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NoConnectionError);
        }

        public int hashCode() {
            return 1773222432;
        }

        @NotNull
        public String toString() {
            return "NoConnectionError";
        }
    }

    /* compiled from: UniversalStateError.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/data/UniversalStateError$ServerError;", "Lcom/expedia/data/UniversalStateError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ServerError extends UniversalStateError {
        public static final int $stable = 0;

        @NotNull
        public static final ServerError INSTANCE = new ServerError();

        private ServerError() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ServerError);
        }

        public int hashCode() {
            return -894599652;
        }

        @NotNull
        public String toString() {
            return "ServerError";
        }
    }

    public /* synthetic */ UniversalStateError(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private UniversalStateError() {
    }
}
