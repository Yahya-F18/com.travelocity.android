package com.expedia.flights.shared.accessibility;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ViewType.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/shared/accessibility/ViewType;", "", "<init>", "()V", "ListItem", "Widget", "Lcom/expedia/flights/shared/accessibility/ViewType$ListItem;", "Lcom/expedia/flights/shared/accessibility/ViewType$Widget;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class ViewType {
    public static final int $stable = 0;

    /* compiled from: ViewType.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/shared/accessibility/ViewType$ListItem;", "Lcom/expedia/flights/shared/accessibility/ViewType;", "position", "", "id", "<init>", "(ILjava/lang/Integer;)V", "getPosition", "()I", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ListItem extends ViewType {
        public static final int $stable = 0;
        private final Integer id;
        private final int position;

        public ListItem(int i14, Integer num) {
            super(null);
            this.position = i14;
            this.id = num;
        }

        public final Integer getId() {
            return this.id;
        }

        public final int getPosition() {
            return this.position;
        }

        public /* synthetic */ ListItem(int i14, Integer num, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, (i15 & 2) != 0 ? null : num);
        }
    }

    /* compiled from: ViewType.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/shared/accessibility/ViewType$Widget;", "Lcom/expedia/flights/shared/accessibility/ViewType;", "id", "", "<init>", "(I)V", "getId", "()I", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Widget extends ViewType {
        public static final int $stable = 0;
        private final int id;

        public Widget(int i14) {
            super(null);
            this.id = i14;
        }

        public final int getId() {
            return this.id;
        }
    }

    public /* synthetic */ ViewType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ViewType() {
    }
}
