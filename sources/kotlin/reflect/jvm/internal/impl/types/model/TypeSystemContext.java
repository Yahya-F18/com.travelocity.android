package kotlin.reflect.jvm.internal.impl.types.model;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeSystemContext.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public interface TypeSystemContext extends TypeSystemOptimizationContext {
    /* renamed from: A */
    boolean mo128693A(@NotNull SimpleTypeMarker simpleTypeMarker);

    @NotNull
    /* renamed from: A0 */
    List<TypeParameterMarker> mo128694A0(@NotNull TypeConstructorMarker typeConstructorMarker);

    @NotNull
    /* renamed from: B */
    List<KotlinTypeMarker> mo128695B(@NotNull TypeParameterMarker typeParameterMarker);

    /* renamed from: B0 */
    boolean mo128696B0(@NotNull KotlinTypeMarker kotlinTypeMarker);

    /* renamed from: C0 */
    TypeParameterMarker mo128698C0(@NotNull TypeVariableTypeConstructorMarker typeVariableTypeConstructorMarker);

    /* renamed from: D */
    List<SimpleTypeMarker> mo128699D(@NotNull SimpleTypeMarker simpleTypeMarker, @NotNull TypeConstructorMarker typeConstructorMarker);

    /* renamed from: D0 */
    boolean mo128700D0(@NotNull KotlinTypeMarker kotlinTypeMarker);

    /* renamed from: E */
    boolean mo128701E(@NotNull TypeConstructorMarker typeConstructorMarker);

    /* renamed from: E0 */
    SimpleTypeMarker mo128702E0(@NotNull SimpleTypeMarker simpleTypeMarker, @NotNull CaptureStatus captureStatus);

    /* renamed from: F */
    boolean mo128703F(@NotNull CapturedTypeMarker capturedTypeMarker);

    /* renamed from: F0 */
    DefinitelyNotNullTypeMarker mo128704F0(@NotNull SimpleTypeMarker simpleTypeMarker);

    /* renamed from: G */
    boolean mo128705G(@NotNull KotlinTypeMarker kotlinTypeMarker);

    /* renamed from: G0 */
    boolean mo128706G0(@NotNull TypeConstructorMarker typeConstructorMarker);

    @NotNull
    /* renamed from: H */
    TypeConstructorMarker mo128707H(@NotNull KotlinTypeMarker kotlinTypeMarker);

    /* renamed from: H0 */
    DynamicTypeMarker mo128708H0(@NotNull FlexibleTypeMarker flexibleTypeMarker);

    /* renamed from: I */
    boolean mo128709I(@NotNull TypeConstructorMarker typeConstructorMarker);

    /* renamed from: I0 */
    boolean mo128710I0(@NotNull TypeConstructorMarker typeConstructorMarker, @NotNull TypeConstructorMarker typeConstructorMarker2);

    /* renamed from: J */
    boolean mo128711J(@NotNull KotlinTypeMarker kotlinTypeMarker);

    /* renamed from: K */
    FlexibleTypeMarker mo128712K(@NotNull KotlinTypeMarker kotlinTypeMarker);

    @NotNull
    /* renamed from: L */
    CaptureStatus mo128714L(@NotNull CapturedTypeMarker capturedTypeMarker);

    @NotNull
    /* renamed from: M */
    TypeArgumentMarker mo128716M(@NotNull CapturedTypeConstructorMarker capturedTypeConstructorMarker);

    /* renamed from: N */
    KotlinTypeMarker mo128717N(@NotNull CapturedTypeMarker capturedTypeMarker);

    /* renamed from: O */
    boolean mo128718O(@NotNull TypeConstructorMarker typeConstructorMarker);

    /* renamed from: P */
    boolean mo128719P(@NotNull TypeConstructorMarker typeConstructorMarker);

    @NotNull
    /* renamed from: Q */
    SimpleTypeMarker mo128720Q(@NotNull KotlinTypeMarker kotlinTypeMarker);

    @NotNull
    /* renamed from: R */
    TypeVariance mo128721R(@NotNull TypeArgumentMarker typeArgumentMarker);

    @NotNull
    /* renamed from: T */
    KotlinTypeMarker mo128723T(@NotNull TypeArgumentMarker typeArgumentMarker);

    /* renamed from: V */
    boolean mo128725V(@NotNull CapturedTypeMarker capturedTypeMarker);

    /* renamed from: W */
    boolean mo128726W(@NotNull TypeParameterMarker typeParameterMarker, TypeConstructorMarker typeConstructorMarker);

    @NotNull
    /* renamed from: X */
    TypeArgumentListMarker mo128727X(@NotNull SimpleTypeMarker simpleTypeMarker);

    /* renamed from: Y */
    boolean mo128728Y(@NotNull KotlinTypeMarker kotlinTypeMarker);

    @NotNull
    /* renamed from: Z */
    TypeParameterMarker mo128729Z(@NotNull TypeConstructorMarker typeConstructorMarker, int i14);

    /* renamed from: a */
    SimpleTypeMarker mo128730a(@NotNull KotlinTypeMarker kotlinTypeMarker);

    /* renamed from: a0 */
    TypeParameterMarker mo128731a0(@NotNull TypeConstructorMarker typeConstructorMarker);

    /* renamed from: b */
    CapturedTypeMarker mo128732b(@NotNull SimpleTypeMarker simpleTypeMarker);

    /* renamed from: b0 */
    boolean mo128733b0(@NotNull KotlinTypeMarker kotlinTypeMarker);

    /* renamed from: c */
    boolean mo128734c(@NotNull SimpleTypeMarker simpleTypeMarker);

    @NotNull
    /* renamed from: c0 */
    TypeVariance mo128735c0(@NotNull TypeParameterMarker typeParameterMarker);

    @NotNull
    /* renamed from: d */
    SimpleTypeMarker mo128736d(@NotNull FlexibleTypeMarker flexibleTypeMarker);

    /* renamed from: d0 */
    int mo128737d0(@NotNull TypeArgumentListMarker typeArgumentListMarker);

    @NotNull
    /* renamed from: e */
    TypeConstructorMarker mo128738e(@NotNull SimpleTypeMarker simpleTypeMarker);

    @NotNull
    /* renamed from: e0 */
    List<TypeArgumentMarker> mo128739e0(@NotNull KotlinTypeMarker kotlinTypeMarker);

    @NotNull
    /* renamed from: f */
    SimpleTypeMarker mo128740f(@NotNull SimpleTypeMarker simpleTypeMarker, boolean z14);

    @NotNull
    /* renamed from: g */
    SimpleTypeMarker mo128742g(@NotNull FlexibleTypeMarker flexibleTypeMarker);

    @NotNull
    /* renamed from: g0 */
    TypeArgumentMarker mo128743g0(@NotNull KotlinTypeMarker kotlinTypeMarker);

    @NotNull
    /* renamed from: h0 */
    CapturedTypeConstructorMarker mo128745h0(@NotNull CapturedTypeMarker capturedTypeMarker);

    /* renamed from: i */
    int mo128746i(@NotNull KotlinTypeMarker kotlinTypeMarker);

    @NotNull
    /* renamed from: i0 */
    TypeArgumentMarker mo128747i0(@NotNull KotlinTypeMarker kotlinTypeMarker, int i14);

    /* renamed from: j */
    boolean mo128748j(@NotNull KotlinTypeMarker kotlinTypeMarker);

    @NotNull
    /* renamed from: k */
    TypeArgumentMarker mo128750k(@NotNull TypeArgumentListMarker typeArgumentListMarker, int i14);

    /* renamed from: k0 */
    boolean mo128751k0(@NotNull KotlinTypeMarker kotlinTypeMarker);

    /* renamed from: l0 */
    boolean mo128753l0(@NotNull KotlinTypeMarker kotlinTypeMarker);

    @NotNull
    /* renamed from: m */
    KotlinTypeMarker mo128754m(@NotNull KotlinTypeMarker kotlinTypeMarker, boolean z14);

    /* renamed from: m0 */
    TypeArgumentMarker mo128755m0(@NotNull SimpleTypeMarker simpleTypeMarker, int i14);

    @NotNull
    /* renamed from: n */
    SimpleTypeMarker mo128756n(@NotNull DefinitelyNotNullTypeMarker definitelyNotNullTypeMarker);

    /* renamed from: n0 */
    boolean mo128757n0(@NotNull SimpleTypeMarker simpleTypeMarker);

    /* renamed from: o */
    boolean mo128758o(@NotNull TypeArgumentMarker typeArgumentMarker);

    /* renamed from: o0 */
    int mo128759o0(@NotNull TypeConstructorMarker typeConstructorMarker);

    /* renamed from: p */
    boolean mo128760p(@NotNull KotlinTypeMarker kotlinTypeMarker);

    @NotNull
    /* renamed from: q */
    KotlinTypeMarker mo128762q(@NotNull Collection<? extends KotlinTypeMarker> collection);

    @NotNull
    /* renamed from: q0 */
    SimpleTypeMarker mo128763q0(@NotNull SimpleTypeMarker simpleTypeMarker);

    @NotNull
    /* renamed from: r */
    SimpleTypeMarker mo128764r(@NotNull KotlinTypeMarker kotlinTypeMarker);

    @NotNull
    /* renamed from: r0 */
    Collection<KotlinTypeMarker> mo128765r0(@NotNull TypeConstructorMarker typeConstructorMarker);

    /* renamed from: s */
    boolean mo128766s(@NotNull SimpleTypeMarker simpleTypeMarker);

    @NotNull
    /* renamed from: s0 */
    Collection<KotlinTypeMarker> mo128767s0(@NotNull SimpleTypeMarker simpleTypeMarker);

    /* renamed from: t */
    boolean mo128768t(@NotNull KotlinTypeMarker kotlinTypeMarker);

    /* renamed from: t0 */
    boolean mo128769t0(@NotNull KotlinTypeMarker kotlinTypeMarker);

    @NotNull
    /* renamed from: u0 */
    TypeCheckerState.SupertypesPolicy mo128771u0(@NotNull SimpleTypeMarker simpleTypeMarker);

    /* renamed from: v */
    boolean mo128772v(@NotNull TypeConstructorMarker typeConstructorMarker);

    /* renamed from: v0 */
    boolean mo128773v0(@NotNull SimpleTypeMarker simpleTypeMarker);

    /* renamed from: w */
    boolean mo128774w(@NotNull SimpleTypeMarker simpleTypeMarker);

    /* renamed from: x */
    boolean mo128776x(@NotNull TypeConstructorMarker typeConstructorMarker);

    @NotNull
    /* renamed from: x0 */
    KotlinTypeMarker mo128777x0(@NotNull KotlinTypeMarker kotlinTypeMarker, boolean z14);

    @NotNull
    /* renamed from: y0 */
    KotlinTypeMarker mo128779y0(@NotNull KotlinTypeMarker kotlinTypeMarker);

    /* renamed from: z */
    boolean mo128780z(@NotNull SimpleTypeMarker simpleTypeMarker);
}
