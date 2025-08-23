package com.expedia.profile.navigation.navigationgraph;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.google.android.libraries.places.api.model.PlaceTypes;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Screen.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0006\r\u000e\u000f\u0010\u0011\u0012B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\b\u001a\u00020\u00032\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\n\"\u00020\u0003H\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/profile/navigation/navigationgraph/Screen;", "", PlaceTypes.ROUTE, "", "<init>", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "withArguments", Condition.JSON_PROPERTY_ARGUMENTS, "", "withArguments$profile_release", "([Ljava/lang/String;)Ljava/lang/String;", "BrandsLists", "ExpediaCategory", "HotelsCategory", "VrboCategory", "Channels", "ChannelCategoryForm", "Lcom/expedia/profile/navigation/navigationgraph/Screen$BrandsLists;", "Lcom/expedia/profile/navigation/navigationgraph/Screen$ChannelCategoryForm;", "Lcom/expedia/profile/navigation/navigationgraph/Screen$Channels;", "Lcom/expedia/profile/navigation/navigationgraph/Screen$ExpediaCategory;", "Lcom/expedia/profile/navigation/navigationgraph/Screen$HotelsCategory;", "Lcom/expedia/profile/navigation/navigationgraph/Screen$VrboCategory;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public abstract class Screen {
    public static final int $stable = 0;

    @NotNull
    private final String route;

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/profile/navigation/navigationgraph/Screen$BrandsLists;", "Lcom/expedia/profile/navigation/navigationgraph/Screen;", "<init>", "()V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class BrandsLists extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final BrandsLists INSTANCE = new BrandsLists();

        private BrandsLists() {
            super("/brands", null);
        }
    }

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/profile/navigation/navigationgraph/Screen$ChannelCategoryForm;", "Lcom/expedia/profile/navigation/navigationgraph/Screen;", "<init>", "()V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ChannelCategoryForm extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final ChannelCategoryForm INSTANCE = new ChannelCategoryForm();

        private ChannelCategoryForm() {
            super("/CategoryForm/{category_type}/{sub_experience_type}", null);
        }
    }

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/profile/navigation/navigationgraph/Screen$Channels;", "Lcom/expedia/profile/navigation/navigationgraph/Screen;", "<init>", "()V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Channels extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final Channels INSTANCE = new Channels();

        private Channels() {
            super("/channels/{sub_experience_type}", null);
        }
    }

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/profile/navigation/navigationgraph/Screen$ExpediaCategory;", "Lcom/expedia/profile/navigation/navigationgraph/Screen;", "<init>", "()V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ExpediaCategory extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final ExpediaCategory INSTANCE = new ExpediaCategory();

        private ExpediaCategory() {
            super("/account/communications/expedia", null);
        }
    }

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/profile/navigation/navigationgraph/Screen$HotelsCategory;", "Lcom/expedia/profile/navigation/navigationgraph/Screen;", "<init>", "()V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class HotelsCategory extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final HotelsCategory INSTANCE = new HotelsCategory();

        private HotelsCategory() {
            super("/account/communications/hotels", null);
        }
    }

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/profile/navigation/navigationgraph/Screen$VrboCategory;", "Lcom/expedia/profile/navigation/navigationgraph/Screen;", "<init>", "()V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class VrboCategory extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final VrboCategory INSTANCE = new VrboCategory();

        private VrboCategory() {
            super("/account/communications/vrbo", null);
        }
    }

    public /* synthetic */ Screen(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getRoute() {
        return this.route;
    }

    @NotNull
    public final String withArguments$profile_release(@NotNull String... arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.route);
        ArrayList arrayList = new ArrayList();
        for (String str : arguments) {
            if (str.length() > 0) {
                arrayList.add(str);
            }
        }
        sb4.append(CollectionsKt.m123302E0(arrayList, AgentHeaderCreator.AGENT_DIVIDER, AgentHeaderCreator.AGENT_DIVIDER, null, 0, null, null, 60, null));
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private Screen(String str) {
        this.route = str;
    }
}
