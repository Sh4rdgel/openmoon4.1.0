package org.lwjgl.opengl;

import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.Set;
import javax.annotation.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.Checks;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.NativeType;

public class GL11 {
    public static final int GL_ACCUM = 256;
    public static final int GL_LOAD = 257;
    public static final int GL_RETURN = 258;
    public static final int GL_MULT = 259;
    public static final int GL_ADD = 260;
    public static final int GL_NEVER = 512;
    public static final int GL_LESS = 513;
    public static final int GL_EQUAL = 514;
    public static final int GL_LEQUAL = 515;
    public static final int GL_GREATER = 516;
    public static final int GL_NOTEQUAL = 517;
    public static final int GL_GEQUAL = 518;
    public static final int GL_ALWAYS = 519;
    public static final int GL_CURRENT_BIT = 1;
    public static final int GL_POINT_BIT = 2;
    public static final int GL_LINE_BIT = 4;
    public static final int GL_POLYGON_BIT = 8;
    public static final int GL_POLYGON_STIPPLE_BIT = 16;
    public static final int GL_PIXEL_MODE_BIT = 32;
    public static final int GL_LIGHTING_BIT = 64;
    public static final int GL_FOG_BIT = 128;
    public static final int GL_DEPTH_BUFFER_BIT = 256;
    public static final int GL_ACCUM_BUFFER_BIT = 512;
    public static final int GL_STENCIL_BUFFER_BIT = 1024;
    public static final int GL_VIEWPORT_BIT = 2048;
    public static final int GL_TRANSFORM_BIT = 4096;
    public static final int GL_ENABLE_BIT = 8192;
    public static final int GL_COLOR_BUFFER_BIT = 16384;
    public static final int GL_HINT_BIT = 32768;
    public static final int GL_EVAL_BIT = 65536;
    public static final int GL_LIST_BIT = 131072;
    public static final int GL_TEXTURE_BIT = 262144;
    public static final int GL_SCISSOR_BIT = 524288;
    public static final int GL_ALL_ATTRIB_BITS = 1048575;
    public static final int GL_POINTS = 0;
    public static final int GL_LINES = 1;
    public static final int GL_LINE_LOOP = 2;
    public static final int GL_LINE_STRIP = 3;
    public static final int GL_TRIANGLES = 4;
    public static final int GL_TRIANGLE_STRIP = 5;
    public static final int GL_TRIANGLE_FAN = 6;
    public static final int GL_QUADS = 7;
    public static final int GL_QUAD_STRIP = 8;
    public static final int GL_POLYGON = 9;
    public static final int GL_ZERO = 0;
    public static final int GL_ONE = 1;
    public static final int GL_SRC_COLOR = 768;
    public static final int GL_ONE_MINUS_SRC_COLOR = 769;
    public static final int GL_SRC_ALPHA = 770;
    public static final int GL_ONE_MINUS_SRC_ALPHA = 771;
    public static final int GL_DST_ALPHA = 772;
    public static final int GL_ONE_MINUS_DST_ALPHA = 773;
    public static final int GL_DST_COLOR = 774;
    public static final int GL_ONE_MINUS_DST_COLOR = 775;
    public static final int GL_SRC_ALPHA_SATURATE = 776;
    public static final int GL_TRUE = 1;
    public static final int GL_FALSE = 0;
    public static final int GL_CLIP_PLANE0 = 12288;
    public static final int GL_CLIP_PLANE1 = 12289;
    public static final int GL_CLIP_PLANE2 = 12290;
    public static final int GL_CLIP_PLANE3 = 12291;
    public static final int GL_CLIP_PLANE4 = 12292;
    public static final int GL_CLIP_PLANE5 = 12293;
    public static final int GL_BYTE = 5120;
    public static final int GL_UNSIGNED_BYTE = 5121;
    public static final int GL_SHORT = 5122;
    public static final int GL_UNSIGNED_SHORT = 5123;
    public static final int GL_INT = 5124;
    public static final int GL_UNSIGNED_INT = 5125;
    public static final int GL_FLOAT = 5126;
    public static final int GL_2_BYTES = 5127;
    public static final int GL_3_BYTES = 5128;
    public static final int GL_4_BYTES = 5129;
    public static final int GL_DOUBLE = 5130;
    public static final int GL_NONE = 0;
    public static final int GL_FRONT_LEFT = 1024;
    public static final int GL_FRONT_RIGHT = 1025;
    public static final int GL_BACK_LEFT = 1026;
    public static final int GL_BACK_RIGHT = 1027;
    public static final int GL_FRONT = 1028;
    public static final int GL_BACK = 1029;
    public static final int GL_LEFT = 1030;
    public static final int GL_RIGHT = 1031;
    public static final int GL_FRONT_AND_BACK = 1032;
    public static final int GL_AUX0 = 1033;
    public static final int GL_AUX1 = 1034;
    public static final int GL_AUX2 = 1035;
    public static final int GL_AUX3 = 1036;
    public static final int GL_NO_ERROR = 0;
    public static final int GL_INVALID_ENUM = 1280;
    public static final int GL_INVALID_VALUE = 1281;
    public static final int GL_INVALID_OPERATION = 1282;
    public static final int GL_STACK_OVERFLOW = 1283;
    public static final int GL_STACK_UNDERFLOW = 1284;
    public static final int GL_OUT_OF_MEMORY = 1285;
    public static final int GL_2D = 1536;
    public static final int GL_3D = 1537;
    public static final int GL_3D_COLOR = 1538;
    public static final int GL_3D_COLOR_TEXTURE = 1539;
    public static final int GL_4D_COLOR_TEXTURE = 1540;
    public static final int GL_PASS_THROUGH_TOKEN = 1792;
    public static final int GL_POINT_TOKEN = 1793;
    public static final int GL_LINE_TOKEN = 1794;
    public static final int GL_POLYGON_TOKEN = 1795;
    public static final int GL_BITMAP_TOKEN = 1796;
    public static final int GL_DRAW_PIXEL_TOKEN = 1797;
    public static final int GL_COPY_PIXEL_TOKEN = 1798;
    public static final int GL_LINE_RESET_TOKEN = 1799;
    public static final int GL_EXP = 2048;
    public static final int GL_EXP2 = 2049;
    public static final int GL_CW = 2304;
    public static final int GL_CCW = 2305;
    public static final int GL_COEFF = 2560;
    public static final int GL_ORDER = 2561;
    public static final int GL_DOMAIN = 2562;
    public static final int GL_CURRENT_COLOR = 2816;
    public static final int GL_CURRENT_INDEX = 2817;
    public static final int GL_CURRENT_NORMAL = 2818;
    public static final int GL_CURRENT_TEXTURE_COORDS = 2819;
    public static final int GL_CURRENT_RASTER_COLOR = 2820;
    public static final int GL_CURRENT_RASTER_INDEX = 2821;
    public static final int GL_CURRENT_RASTER_TEXTURE_COORDS = 2822;
    public static final int GL_CURRENT_RASTER_POSITION = 2823;
    public static final int GL_CURRENT_RASTER_POSITION_VALID = 2824;
    public static final int GL_CURRENT_RASTER_DISTANCE = 2825;
    public static final int GL_POINT_SMOOTH = 2832;
    public static final int GL_POINT_SIZE = 2833;
    public static final int GL_POINT_SIZE_RANGE = 2834;
    public static final int GL_POINT_SIZE_GRANULARITY = 2835;
    public static final int GL_LINE_SMOOTH = 2848;
    public static final int GL_LINE_WIDTH = 2849;
    public static final int GL_LINE_WIDTH_RANGE = 2850;
    public static final int GL_LINE_WIDTH_GRANULARITY = 2851;
    public static final int GL_LINE_STIPPLE = 2852;
    public static final int GL_LINE_STIPPLE_PATTERN = 2853;
    public static final int GL_LINE_STIPPLE_REPEAT = 2854;
    public static final int GL_LIST_MODE = 2864;
    public static final int GL_MAX_LIST_NESTING = 2865;
    public static final int GL_LIST_BASE = 2866;
    public static final int GL_LIST_INDEX = 2867;
    public static final int GL_POLYGON_MODE = 2880;
    public static final int GL_POLYGON_SMOOTH = 2881;
    public static final int GL_POLYGON_STIPPLE = 2882;
    public static final int GL_EDGE_FLAG = 2883;
    public static final int GL_CULL_FACE = 2884;
    public static final int GL_CULL_FACE_MODE = 2885;
    public static final int GL_FRONT_FACE = 2886;
    public static final int GL_LIGHTING = 2896;
    public static final int GL_LIGHT_MODEL_LOCAL_VIEWER = 2897;
    public static final int GL_LIGHT_MODEL_TWO_SIDE = 2898;
    public static final int GL_LIGHT_MODEL_AMBIENT = 2899;
    public static final int GL_SHADE_MODEL = 2900;
    public static final int GL_COLOR_MATERIAL_FACE = 2901;
    public static final int GL_COLOR_MATERIAL_PARAMETER = 2902;
    public static final int GL_COLOR_MATERIAL = 2903;
    public static final int GL_FOG = 2912;
    public static final int GL_FOG_INDEX = 2913;
    public static final int GL_FOG_DENSITY = 2914;
    public static final int GL_FOG_START = 2915;
    public static final int GL_FOG_END = 2916;
    public static final int GL_FOG_MODE = 2917;
    public static final int GL_FOG_COLOR = 2918;
    public static final int GL_DEPTH_RANGE = 2928;
    public static final int GL_DEPTH_TEST = 2929;
    public static final int GL_DEPTH_WRITEMASK = 2930;
    public static final int GL_DEPTH_CLEAR_VALUE = 2931;
    public static final int GL_DEPTH_FUNC = 2932;
    public static final int GL_ACCUM_CLEAR_VALUE = 2944;
    public static final int GL_STENCIL_TEST = 2960;
    public static final int GL_STENCIL_CLEAR_VALUE = 2961;
    public static final int GL_STENCIL_FUNC = 2962;
    public static final int GL_STENCIL_VALUE_MASK = 2963;
    public static final int GL_STENCIL_FAIL = 2964;
    public static final int GL_STENCIL_PASS_DEPTH_FAIL = 2965;
    public static final int GL_STENCIL_PASS_DEPTH_PASS = 2966;
    public static final int GL_STENCIL_REF = 2967;
    public static final int GL_STENCIL_WRITEMASK = 2968;
    public static final int GL_MATRIX_MODE = 2976;
    public static final int GL_NORMALIZE = 2977;
    public static final int GL_VIEWPORT = 2978;
    public static final int GL_MODELVIEW_STACK_DEPTH = 2979;
    public static final int GL_PROJECTION_STACK_DEPTH = 2980;
    public static final int GL_TEXTURE_STACK_DEPTH = 2981;
    public static final int GL_MODELVIEW_MATRIX = 2982;
    public static final int GL_PROJECTION_MATRIX = 2983;
    public static final int GL_TEXTURE_MATRIX = 2984;
    public static final int GL_ATTRIB_STACK_DEPTH = 2992;
    public static final int GL_CLIENT_ATTRIB_STACK_DEPTH = 2993;
    public static final int GL_ALPHA_TEST = 3008;
    public static final int GL_ALPHA_TEST_FUNC = 3009;
    public static final int GL_ALPHA_TEST_REF = 3010;
    public static final int GL_DITHER = 3024;
    public static final int GL_BLEND_DST = 3040;
    public static final int GL_BLEND_SRC = 3041;
    public static final int GL_BLEND = 3042;
    public static final int GL_LOGIC_OP_MODE = 3056;
    public static final int GL_INDEX_LOGIC_OP = 3057;
    public static final int GL_LOGIC_OP = 3057;
    public static final int GL_COLOR_LOGIC_OP = 3058;
    public static final int GL_AUX_BUFFERS = 3072;
    public static final int GL_DRAW_BUFFER = 3073;
    public static final int GL_READ_BUFFER = 3074;
    public static final int GL_SCISSOR_BOX = 3088;
    public static final int GL_SCISSOR_TEST = 3089;
    public static final int GL_INDEX_CLEAR_VALUE = 3104;
    public static final int GL_INDEX_WRITEMASK = 3105;
    public static final int GL_COLOR_CLEAR_VALUE = 3106;
    public static final int GL_COLOR_WRITEMASK = 3107;
    public static final int GL_INDEX_MODE = 3120;
    public static final int GL_RGBA_MODE = 3121;
    public static final int GL_DOUBLEBUFFER = 3122;
    public static final int GL_STEREO = 3123;
    public static final int GL_RENDER_MODE = 3136;
    public static final int GL_PERSPECTIVE_CORRECTION_HINT = 3152;
    public static final int GL_POINT_SMOOTH_HINT = 3153;
    public static final int GL_LINE_SMOOTH_HINT = 3154;
    public static final int GL_POLYGON_SMOOTH_HINT = 3155;
    public static final int GL_FOG_HINT = 3156;
    public static final int GL_TEXTURE_GEN_S = 3168;
    public static final int GL_TEXTURE_GEN_T = 3169;
    public static final int GL_TEXTURE_GEN_R = 3170;
    public static final int GL_TEXTURE_GEN_Q = 3171;
    public static final int GL_PIXEL_MAP_I_TO_I = 3184;
    public static final int GL_PIXEL_MAP_S_TO_S = 3185;
    public static final int GL_PIXEL_MAP_I_TO_R = 3186;
    public static final int GL_PIXEL_MAP_I_TO_G = 3187;
    public static final int GL_PIXEL_MAP_I_TO_B = 3188;
    public static final int GL_PIXEL_MAP_I_TO_A = 3189;
    public static final int GL_PIXEL_MAP_R_TO_R = 3190;
    public static final int GL_PIXEL_MAP_G_TO_G = 3191;
    public static final int GL_PIXEL_MAP_B_TO_B = 3192;
    public static final int GL_PIXEL_MAP_A_TO_A = 3193;
    public static final int GL_PIXEL_MAP_I_TO_I_SIZE = 3248;
    public static final int GL_PIXEL_MAP_S_TO_S_SIZE = 3249;
    public static final int GL_PIXEL_MAP_I_TO_R_SIZE = 3250;
    public static final int GL_PIXEL_MAP_I_TO_G_SIZE = 3251;
    public static final int GL_PIXEL_MAP_I_TO_B_SIZE = 3252;
    public static final int GL_PIXEL_MAP_I_TO_A_SIZE = 3253;
    public static final int GL_PIXEL_MAP_R_TO_R_SIZE = 3254;
    public static final int GL_PIXEL_MAP_G_TO_G_SIZE = 3255;
    public static final int GL_PIXEL_MAP_B_TO_B_SIZE = 3256;
    public static final int GL_PIXEL_MAP_A_TO_A_SIZE = 3257;
    public static final int GL_UNPACK_SWAP_BYTES = 3312;
    public static final int GL_UNPACK_LSB_FIRST = 3313;
    public static final int GL_UNPACK_ROW_LENGTH = 3314;
    public static final int GL_UNPACK_SKIP_ROWS = 3315;
    public static final int GL_UNPACK_SKIP_PIXELS = 3316;
    public static final int GL_UNPACK_ALIGNMENT = 3317;
    public static final int GL_PACK_SWAP_BYTES = 3328;
    public static final int GL_PACK_LSB_FIRST = 3329;
    public static final int GL_PACK_ROW_LENGTH = 3330;
    public static final int GL_PACK_SKIP_ROWS = 3331;
    public static final int GL_PACK_SKIP_PIXELS = 3332;
    public static final int GL_PACK_ALIGNMENT = 3333;
    public static final int GL_MAP_COLOR = 3344;
    public static final int GL_MAP_STENCIL = 3345;
    public static final int GL_INDEX_SHIFT = 3346;
    public static final int GL_INDEX_OFFSET = 3347;
    public static final int GL_RED_SCALE = 3348;
    public static final int GL_RED_BIAS = 3349;
    public static final int GL_ZOOM_X = 3350;
    public static final int GL_ZOOM_Y = 3351;
    public static final int GL_GREEN_SCALE = 3352;
    public static final int GL_GREEN_BIAS = 3353;
    public static final int GL_BLUE_SCALE = 3354;
    public static final int GL_BLUE_BIAS = 3355;
    public static final int GL_ALPHA_SCALE = 3356;
    public static final int GL_ALPHA_BIAS = 3357;
    public static final int GL_DEPTH_SCALE = 3358;
    public static final int GL_DEPTH_BIAS = 3359;
    public static final int GL_MAX_EVAL_ORDER = 3376;
    public static final int GL_MAX_LIGHTS = 3377;
    public static final int GL_MAX_CLIP_PLANES = 3378;
    public static final int GL_MAX_TEXTURE_SIZE = 3379;
    public static final int GL_MAX_PIXEL_MAP_TABLE = 3380;
    public static final int GL_MAX_ATTRIB_STACK_DEPTH = 3381;
    public static final int GL_MAX_MODELVIEW_STACK_DEPTH = 3382;
    public static final int GL_MAX_NAME_STACK_DEPTH = 3383;
    public static final int GL_MAX_PROJECTION_STACK_DEPTH = 3384;
    public static final int GL_MAX_TEXTURE_STACK_DEPTH = 3385;
    public static final int GL_MAX_VIEWPORT_DIMS = 3386;
    public static final int GL_MAX_CLIENT_ATTRIB_STACK_DEPTH = 3387;
    public static final int GL_SUBPIXEL_BITS = 3408;
    public static final int GL_INDEX_BITS = 3409;
    public static final int GL_RED_BITS = 3410;
    public static final int GL_GREEN_BITS = 3411;
    public static final int GL_BLUE_BITS = 3412;
    public static final int GL_ALPHA_BITS = 3413;
    public static final int GL_DEPTH_BITS = 3414;
    public static final int GL_STENCIL_BITS = 3415;
    public static final int GL_ACCUM_RED_BITS = 3416;
    public static final int GL_ACCUM_GREEN_BITS = 3417;
    public static final int GL_ACCUM_BLUE_BITS = 3418;
    public static final int GL_ACCUM_ALPHA_BITS = 3419;
    public static final int GL_NAME_STACK_DEPTH = 3440;
    public static final int GL_AUTO_NORMAL = 3456;
    public static final int GL_MAP1_COLOR_4 = 3472;
    public static final int GL_MAP1_INDEX = 3473;
    public static final int GL_MAP1_NORMAL = 3474;
    public static final int GL_MAP1_TEXTURE_COORD_1 = 3475;
    public static final int GL_MAP1_TEXTURE_COORD_2 = 3476;
    public static final int GL_MAP1_TEXTURE_COORD_3 = 3477;
    public static final int GL_MAP1_TEXTURE_COORD_4 = 3478;
    public static final int GL_MAP1_VERTEX_3 = 3479;
    public static final int GL_MAP1_VERTEX_4 = 3480;
    public static final int GL_MAP2_COLOR_4 = 3504;
    public static final int GL_MAP2_INDEX = 3505;
    public static final int GL_MAP2_NORMAL = 3506;
    public static final int GL_MAP2_TEXTURE_COORD_1 = 3507;
    public static final int GL_MAP2_TEXTURE_COORD_2 = 3508;
    public static final int GL_MAP2_TEXTURE_COORD_3 = 3509;
    public static final int GL_MAP2_TEXTURE_COORD_4 = 3510;
    public static final int GL_MAP2_VERTEX_3 = 3511;
    public static final int GL_MAP2_VERTEX_4 = 3512;
    public static final int GL_MAP1_GRID_DOMAIN = 3536;
    public static final int GL_MAP1_GRID_SEGMENTS = 3537;
    public static final int GL_MAP2_GRID_DOMAIN = 3538;
    public static final int GL_MAP2_GRID_SEGMENTS = 3539;
    public static final int GL_TEXTURE_1D = 3552;
    public static final int GL_TEXTURE_2D = 3553;
    public static final int GL_FEEDBACK_BUFFER_POINTER = 3568;
    public static final int GL_FEEDBACK_BUFFER_SIZE = 3569;
    public static final int GL_FEEDBACK_BUFFER_TYPE = 3570;
    public static final int GL_SELECTION_BUFFER_POINTER = 3571;
    public static final int GL_SELECTION_BUFFER_SIZE = 3572;
    public static final int GL_TEXTURE_WIDTH = 4096;
    public static final int GL_TEXTURE_HEIGHT = 4097;
    public static final int GL_TEXTURE_INTERNAL_FORMAT = 4099;
    public static final int GL_TEXTURE_COMPONENTS = 4099;
    public static final int GL_TEXTURE_BORDER_COLOR = 4100;
    public static final int GL_TEXTURE_BORDER = 4101;
    public static final int GL_DONT_CARE = 4352;
    public static final int GL_FASTEST = 4353;
    public static final int GL_NICEST = 4354;
    public static final int GL_LIGHT0 = 16384;
    public static final int GL_LIGHT1 = 16385;
    public static final int GL_LIGHT2 = 16386;
    public static final int GL_LIGHT3 = 16387;
    public static final int GL_LIGHT4 = 16388;
    public static final int GL_LIGHT5 = 16389;
    public static final int GL_LIGHT6 = 16390;
    public static final int GL_LIGHT7 = 16391;
    public static final int GL_AMBIENT = 4608;
    public static final int GL_DIFFUSE = 4609;
    public static final int GL_SPECULAR = 4610;
    public static final int GL_POSITION = 4611;
    public static final int GL_SPOT_DIRECTION = 4612;
    public static final int GL_SPOT_EXPONENT = 4613;
    public static final int GL_SPOT_CUTOFF = 4614;
    public static final int GL_CONSTANT_ATTENUATION = 4615;
    public static final int GL_LINEAR_ATTENUATION = 4616;
    public static final int GL_QUADRATIC_ATTENUATION = 4617;
    public static final int GL_COMPILE = 4864;
    public static final int GL_COMPILE_AND_EXECUTE = 4865;
    public static final int GL_CLEAR = 5376;
    public static final int GL_AND = 5377;
    public static final int GL_AND_REVERSE = 5378;
    public static final int GL_COPY = 5379;
    public static final int GL_AND_INVERTED = 5380;
    public static final int GL_NOOP = 5381;
    public static final int GL_XOR = 5382;
    public static final int GL_OR = 5383;
    public static final int GL_NOR = 5384;
    public static final int GL_EQUIV = 5385;
    public static final int GL_INVERT = 5386;
    public static final int GL_OR_REVERSE = 5387;
    public static final int GL_COPY_INVERTED = 5388;
    public static final int GL_OR_INVERTED = 5389;
    public static final int GL_NAND = 5390;
    public static final int GL_SET = 5391;
    public static final int GL_EMISSION = 5632;
    public static final int GL_SHININESS = 5633;
    public static final int GL_AMBIENT_AND_DIFFUSE = 5634;
    public static final int GL_COLOR_INDEXES = 5635;
    public static final int GL_MODELVIEW = 5888;
    public static final int GL_PROJECTION = 5889;
    public static final int GL_TEXTURE = 5890;
    public static final int GL_COLOR = 6144;
    public static final int GL_DEPTH = 6145;
    public static final int GL_STENCIL = 6146;
    public static final int GL_COLOR_INDEX = 6400;
    public static final int GL_STENCIL_INDEX = 6401;
    public static final int GL_DEPTH_COMPONENT = 6402;
    public static final int GL_RED = 6403;
    public static final int GL_GREEN = 6404;
    public static final int GL_BLUE = 6405;
    public static final int GL_ALPHA = 6406;
    public static final int GL_RGB = 6407;
    public static final int GL_RGBA = 6408;
    public static final int GL_LUMINANCE = 6409;
    public static final int GL_LUMINANCE_ALPHA = 6410;
    public static final int GL_BITMAP = 6656;
    public static final int GL_POINT = 6912;
    public static final int GL_LINE = 6913;
    public static final int GL_FILL = 6914;
    public static final int GL_RENDER = 7168;
    public static final int GL_FEEDBACK = 7169;
    public static final int GL_SELECT = 7170;
    public static final int GL_FLAT = 7424;
    public static final int GL_SMOOTH = 7425;
    public static final int GL_KEEP = 7680;
    public static final int GL_REPLACE = 7681;
    public static final int GL_INCR = 7682;
    public static final int GL_DECR = 7683;
    public static final int GL_VENDOR = 7936;
    public static final int GL_RENDERER = 7937;
    public static final int GL_VERSION = 7938;
    public static final int GL_EXTENSIONS = 7939;
    public static final int GL_S = 8192;
    public static final int GL_T = 8193;
    public static final int GL_R = 8194;
    public static final int GL_Q = 8195;
    public static final int GL_MODULATE = 8448;
    public static final int GL_DECAL = 8449;
    public static final int GL_TEXTURE_ENV_MODE = 8704;
    public static final int GL_TEXTURE_ENV_COLOR = 8705;
    public static final int GL_TEXTURE_ENV = 8960;
    public static final int GL_EYE_LINEAR = 9216;
    public static final int GL_OBJECT_LINEAR = 9217;
    public static final int GL_SPHERE_MAP = 9218;
    public static final int GL_TEXTURE_GEN_MODE = 9472;
    public static final int GL_OBJECT_PLANE = 9473;
    public static final int GL_EYE_PLANE = 9474;
    public static final int GL_NEAREST = 9728;
    public static final int GL_LINEAR = 9729;
    public static final int GL_NEAREST_MIPMAP_NEAREST = 9984;
    public static final int GL_LINEAR_MIPMAP_NEAREST = 9985;
    public static final int GL_NEAREST_MIPMAP_LINEAR = 9986;
    public static final int GL_LINEAR_MIPMAP_LINEAR = 9987;
    public static final int GL_TEXTURE_MAG_FILTER = 10240;
    public static final int GL_TEXTURE_MIN_FILTER = 10241;
    public static final int GL_TEXTURE_WRAP_S = 10242;
    public static final int GL_TEXTURE_WRAP_T = 10243;
    public static final int GL_CLAMP = 10496;
    public static final int GL_REPEAT = 10497;
    public static final int GL_CLIENT_PIXEL_STORE_BIT = 1;
    public static final int GL_CLIENT_VERTEX_ARRAY_BIT = 2;
    public static final int GL_ALL_CLIENT_ATTRIB_BITS = -1;
    public static final int GL_POLYGON_OFFSET_FACTOR = 32824;
    public static final int GL_POLYGON_OFFSET_UNITS = 10752;
    public static final int GL_POLYGON_OFFSET_POINT = 10753;
    public static final int GL_POLYGON_OFFSET_LINE = 10754;
    public static final int GL_POLYGON_OFFSET_FILL = 32823;
    public static final int GL_ALPHA4 = 32827;
    public static final int GL_ALPHA8 = 32828;
    public static final int GL_ALPHA12 = 32829;
    public static final int GL_ALPHA16 = 32830;
    public static final int GL_LUMINANCE4 = 32831;
    public static final int GL_LUMINANCE8 = 32832;
    public static final int GL_LUMINANCE12 = 32833;
    public static final int GL_LUMINANCE16 = 32834;
    public static final int GL_LUMINANCE4_ALPHA4 = 32835;
    public static final int GL_LUMINANCE6_ALPHA2 = 32836;
    public static final int GL_LUMINANCE8_ALPHA8 = 32837;
    public static final int GL_LUMINANCE12_ALPHA4 = 32838;
    public static final int GL_LUMINANCE12_ALPHA12 = 32839;
    public static final int GL_LUMINANCE16_ALPHA16 = 32840;
    public static final int GL_INTENSITY = 32841;
    public static final int GL_INTENSITY4 = 32842;
    public static final int GL_INTENSITY8 = 32843;
    public static final int GL_INTENSITY12 = 32844;
    public static final int GL_INTENSITY16 = 32845;
    public static final int GL_R3_G3_B2 = 10768;
    public static final int GL_RGB4 = 32847;
    public static final int GL_RGB5 = 32848;
    public static final int GL_RGB8 = 32849;
    public static final int GL_RGB10 = 32850;
    public static final int GL_RGB12 = 32851;
    public static final int GL_RGB16 = 32852;
    public static final int GL_RGBA2 = 32853;
    public static final int GL_RGBA4 = 32854;
    public static final int GL_RGB5_A1 = 32855;
    public static final int GL_RGBA8 = 32856;
    public static final int GL_RGB10_A2 = 32857;
    public static final int GL_RGBA12 = 32858;
    public static final int GL_RGBA16 = 32859;
    public static final int GL_TEXTURE_RED_SIZE = 32860;
    public static final int GL_TEXTURE_GREEN_SIZE = 32861;
    public static final int GL_TEXTURE_BLUE_SIZE = 32862;
    public static final int GL_TEXTURE_ALPHA_SIZE = 32863;
    public static final int GL_TEXTURE_LUMINANCE_SIZE = 32864;
    public static final int GL_TEXTURE_INTENSITY_SIZE = 32865;
    public static final int GL_PROXY_TEXTURE_1D = 32867;
    public static final int GL_PROXY_TEXTURE_2D = 32868;
    public static final int GL_TEXTURE_PRIORITY = 32870;
    public static final int GL_TEXTURE_RESIDENT = 32871;
    public static final int GL_TEXTURE_BINDING_1D = 32872;
    public static final int GL_TEXTURE_BINDING_2D = 32873;
    public static final int GL_VERTEX_ARRAY = 32884;
    public static final int GL_NORMAL_ARRAY = 32885;
    public static final int GL_COLOR_ARRAY = 32886;
    public static final int GL_INDEX_ARRAY = 32887;
    public static final int GL_TEXTURE_COORD_ARRAY = 32888;
    public static final int GL_EDGE_FLAG_ARRAY = 32889;
    public static final int GL_VERTEX_ARRAY_SIZE = 32890;
    public static final int GL_VERTEX_ARRAY_TYPE = 32891;
    public static final int GL_VERTEX_ARRAY_STRIDE = 32892;
    public static final int GL_NORMAL_ARRAY_TYPE = 32894;
    public static final int GL_NORMAL_ARRAY_STRIDE = 32895;
    public static final int GL_COLOR_ARRAY_SIZE = 32897;
    public static final int GL_COLOR_ARRAY_TYPE = 32898;
    public static final int GL_COLOR_ARRAY_STRIDE = 32899;
    public static final int GL_INDEX_ARRAY_TYPE = 32901;
    public static final int GL_INDEX_ARRAY_STRIDE = 32902;
    public static final int GL_TEXTURE_COORD_ARRAY_SIZE = 32904;
    public static final int GL_TEXTURE_COORD_ARRAY_TYPE = 32905;
    public static final int GL_TEXTURE_COORD_ARRAY_STRIDE = 32906;
    public static final int GL_EDGE_FLAG_ARRAY_STRIDE = 32908;
    public static final int GL_VERTEX_ARRAY_POINTER = 32910;
    public static final int GL_NORMAL_ARRAY_POINTER = 32911;
    public static final int GL_COLOR_ARRAY_POINTER = 32912;
    public static final int GL_INDEX_ARRAY_POINTER = 32913;
    public static final int GL_TEXTURE_COORD_ARRAY_POINTER = 32914;
    public static final int GL_EDGE_FLAG_ARRAY_POINTER = 32915;
    public static final int GL_V2F = 10784;
    public static final int GL_V3F = 10785;
    public static final int GL_C4UB_V2F = 10786;
    public static final int GL_C4UB_V3F = 10787;
    public static final int GL_C3F_V3F = 10788;
    public static final int GL_N3F_V3F = 10789;
    public static final int GL_C4F_N3F_V3F = 10790;
    public static final int GL_T2F_V3F = 10791;
    public static final int GL_T4F_V4F = 10792;
    public static final int GL_T2F_C4UB_V3F = 10793;
    public static final int GL_T2F_C3F_V3F = 10794;
    public static final int GL_T2F_N3F_V3F = 10795;
    public static final int GL_T2F_C4F_N3F_V3F = 10796;
    public static final int GL_T4F_C4F_N3F_V4F = 10797;

    public static void glColorPointer(int size, boolean unsigned, int stride, ByteBuffer pointer) {
        glColorPointer(size, unsigned ? 5121 : 5120, stride, pointer);
    }

    public static void glColorPointer(int size, int stride, FloatBuffer pointer) {
        glColorPointer(size, 5126, stride, pointer);
    }

    public static void glFog(int pname, FloatBuffer params) {
        glFogfv(pname, params);
    }

    public static void glFog(int pname, IntBuffer params) {
        glFogiv(pname, params);
    }

    public static void glGetBoolean(int pname, ByteBuffer params) {
        glGetBooleanv(pname, params);
    }

    public static void glGetDouble(int pname, DoubleBuffer params) {
        glGetDoublev(pname, params);
    }

    public static void glGetFloat(int pname, FloatBuffer params) {
        glGetFloatv(pname, params);
    }

    public static void glGetInteger(int pname, IntBuffer params) {
        glGetIntegerv(pname, params);
    }

    public static void glGetLight(int light, int pname, FloatBuffer params) {
        glGetLightfv(light, pname, params);
    }

    public static void glGetLight(int light, int pname, IntBuffer params) {
        glGetLightiv(light, pname, params);
    }

    public static void glGetMap(int target, int query, DoubleBuffer values) {
        glGetMapdv(target, query, values);
    }

    public static void glGetMap(int target, int query, FloatBuffer values) {
        glGetMapfv(target, query, values);
    }

    public static void glGetMap(int target, int query, IntBuffer values) {
        glGetMapiv(target, query, values);
    }

    public static void glGetMaterial(int face, int pname, FloatBuffer params) {
        glGetMaterialfv(face, pname, params);
    }

    public static void glGetMaterial(int face, int pname, IntBuffer params) {
        glGetMaterialiv(face, pname, params);
    }

    public static void glGetPixelMap(int map, FloatBuffer values) {
        glGetPixelMapfv(map, values);
    }

    public static void glGetPixelMapu(int map, IntBuffer values) {
        glGetPixelMapuiv(map, values);
    }

    public static void glGetPixelMapu(int map, ShortBuffer values) {
        glGetPixelMapusv(map, values);
    }

    public static void glGetTexEnv(int target, int pname, FloatBuffer params) {
        glGetTexEnvfv(target, pname, params);
    }

    public static void glGetTexEnv(int target, int pname, IntBuffer params) {
        glGetTexEnviv(target, pname, params);
    }

    public static void glGetTexGen(int coord, int pname, DoubleBuffer params) {
        glGetTexGendv(coord, pname, params);
    }

    public static void glGetTexGen(int coord, int pname, FloatBuffer params) {
        glGetTexGenfv(coord, pname, params);
    }

    public static void glGetTexGen(int coord, int pname, IntBuffer params) {
        glGetTexGeniv(coord, pname, params);
    }

    public static void glGetTexLevelParameter(int target, int level, int pname, FloatBuffer params) {
        glGetTexLevelParameterfv(target, level, pname, params);
    }

    public static void glGetTexLevelParameter(int target, int level, int pname, IntBuffer params) {
        glGetTexLevelParameteriv(target, level, pname, params);
    }

    public static void glGetTexParameter(int target, int pname, FloatBuffer params) {
        glGetTexParameterfv(target, pname, params);
    }

    public static void glGetTexParameter(int target, int pname, IntBuffer params) {
        glGetTexParameteriv(target, pname, params);
    }

    public static void glLight(int light, int pname, FloatBuffer params) {
        glLightfv(light, pname, params);
    }

    public static void glLight(int light, int pname, IntBuffer params) {
        glLightiv(light, pname, params);
    }

    public static void glLightModel(int pname, FloatBuffer params) {
        glLightModelfv(pname, params);
    }

    public static void glLightModel(int pname, IntBuffer params) {
        glLightModeliv(pname, params);
    }

    public static void glLoadMatrix(DoubleBuffer matrix) {
        glLoadMatrixd(matrix);
    }

    public static void glLoadMatrix(FloatBuffer matrix) {
        glLoadMatrixf(matrix);
    }

    public static void glMaterial(int face, int pname, FloatBuffer params) {
        glMaterialfv(face, pname, params);
    }

    public static void glMaterial(int face, int pname, IntBuffer params) {
        glMaterialiv(face, pname, params);
    }

    public static void glMultMatrix(DoubleBuffer matrix) {
        glMultMatrixd(matrix);
    }

    public static void glMultMatrix(FloatBuffer matrix) {
        glMultMatrixf(matrix);
    }

    public static void glNormalPointer(int stride, ByteBuffer pointer) {
        glNormalPointer(5120, stride, pointer);
    }

    public static void glNormalPointer(int stride, FloatBuffer pointer) {
        glNormalPointer(5126, stride, pointer);
    }

    public static void glNormalPointer(int stride, IntBuffer pointer) {
        glNormalPointer(5124, stride, pointer);
    }

    public static void glNormalPointer(int stride, ShortBuffer pointer) {
        glNormalPointer(5122, stride, pointer);
    }

    public static void glPixelMap(int map, FloatBuffer values) {
        glPixelMapfv(map, values);
    }

    public static void glPixelMapu(int map, IntBuffer values) {
        glPixelMapuiv(map, values);
    }

    public static void glPixelMapu(int map, ShortBuffer values) {
        glPixelMapusv(map, values);
    }

    public static void glTexCoordPointer(int size, int stride, FloatBuffer pointer) {
        glTexCoordPointer(size, 5126, stride, pointer);
    }

    public static void glTexCoordPointer(int size, int stride, IntBuffer pointer) {
        glTexCoordPointer(size, 5124, stride, pointer);
    }

    public static void glTexCoordPointer(int size, int stride, ShortBuffer pointer) {
        glTexCoordPointer(size, 5122, stride, pointer);
    }

    public static void glTexEnv(int target, int pname, FloatBuffer params) {
        glTexEnvfv(target, pname, params);
    }

    public static void glTexEnv(int target, int pname, IntBuffer params) {
        glTexEnviv(target, pname, params);
    }

    public static void glTexGen(int coord, int pname, DoubleBuffer params) {
        glTexGendv(coord, pname, params);
    }

    public static void glTexGen(int coord, int pname, FloatBuffer params) {
        glTexGenfv(coord, pname, params);
    }

    public static void glTexGen(int coord, int pname, IntBuffer params) {
        glTexGeniv(coord, pname, params);
    }

    public static void glVertexPointer(int size, int stride, FloatBuffer pointer) {
        glVertexPointer(size, 5126, stride, pointer);
    }

    public static void glVertexPointer(int size, int stride, IntBuffer pointer) {
        glVertexPointer(size, 5124, stride, pointer);
    }

    public static void glVertexPointer(int size, int stride, ShortBuffer pointer) {
        glVertexPointer(size, 5122, stride, pointer);
    }

    protected GL11() {
        throw new UnsupportedOperationException();
    }

    static boolean isAvailable(GLCapabilities caps, Set<String> extensions, boolean forwardCompatible) {
        return (
                forwardCompatible
                    || Checks.checkFunctions(
                        caps.glAccum,
                        caps.glAlphaFunc,
                        caps.glAreTexturesResident,
                        caps.glArrayElement,
                        caps.glBegin,
                        caps.glBitmap,
                        caps.glCallList,
                        caps.glCallLists,
                        caps.glClearAccum,
                        caps.glClearIndex,
                        caps.glClipPlane,
                        caps.glColor3b,
                        caps.glColor3s,
                        caps.glColor3i,
                        caps.glColor3f,
                        caps.glColor3d,
                        caps.glColor3ub,
                        caps.glColor3us,
                        caps.glColor3ui,
                        caps.glColor3bv,
                        caps.glColor3sv,
                        caps.glColor3iv,
                        caps.glColor3fv,
                        caps.glColor3dv,
                        caps.glColor3ubv,
                        caps.glColor3usv,
                        caps.glColor3uiv,
                        caps.glColor4b,
                        caps.glColor4s,
                        caps.glColor4i,
                        caps.glColor4f,
                        caps.glColor4d,
                        caps.glColor4ub,
                        caps.glColor4us,
                        caps.glColor4ui,
                        caps.glColor4bv,
                        caps.glColor4sv,
                        caps.glColor4iv,
                        caps.glColor4fv,
                        caps.glColor4dv,
                        caps.glColor4ubv,
                        caps.glColor4usv,
                        caps.glColor4uiv,
                        caps.glColorMaterial,
                        caps.glColorPointer,
                        caps.glCopyPixels,
                        caps.glDeleteLists,
                        caps.glDrawPixels,
                        caps.glEdgeFlag,
                        caps.glEdgeFlagv,
                        caps.glEdgeFlagPointer,
                        caps.glEnd,
                        caps.glEvalCoord1f,
                        caps.glEvalCoord1fv,
                        caps.glEvalCoord1d,
                        caps.glEvalCoord1dv,
                        caps.glEvalCoord2f,
                        caps.glEvalCoord2fv,
                        caps.glEvalCoord2d,
                        caps.glEvalCoord2dv,
                        caps.glEvalMesh1,
                        caps.glEvalMesh2,
                        caps.glEvalPoint1,
                        caps.glEvalPoint2,
                        caps.glFeedbackBuffer,
                        caps.glFogi,
                        caps.glFogiv,
                        caps.glFogf,
                        caps.glFogfv,
                        caps.glGenLists,
                        caps.glGetClipPlane,
                        caps.glGetLightiv,
                        caps.glGetLightfv,
                        caps.glGetMapiv,
                        caps.glGetMapfv,
                        caps.glGetMapdv,
                        caps.glGetMaterialiv,
                        caps.glGetMaterialfv,
                        caps.glGetPixelMapfv,
                        caps.glGetPixelMapusv,
                        caps.glGetPixelMapuiv,
                        caps.glGetPolygonStipple,
                        caps.glGetTexEnviv,
                        caps.glGetTexEnvfv,
                        caps.glGetTexGeniv,
                        caps.glGetTexGenfv,
                        caps.glGetTexGendv,
                        caps.glIndexi,
                        caps.glIndexub,
                        caps.glIndexs,
                        caps.glIndexf,
                        caps.glIndexd,
                        caps.glIndexiv,
                        caps.glIndexubv,
                        caps.glIndexsv,
                        caps.glIndexfv,
                        caps.glIndexdv,
                        caps.glIndexMask,
                        caps.glIndexPointer,
                        caps.glInitNames,
                        caps.glInterleavedArrays,
                        caps.glIsList,
                        caps.glLightModeli,
                        caps.glLightModelf,
                        caps.glLightModeliv,
                        caps.glLightModelfv,
                        caps.glLighti,
                        caps.glLightf,
                        caps.glLightiv,
                        caps.glLightfv,
                        caps.glLineStipple,
                        caps.glListBase,
                        caps.glLoadMatrixf,
                        caps.glLoadMatrixd,
                        caps.glLoadIdentity,
                        caps.glLoadName,
                        caps.glMap1f,
                        caps.glMap1d,
                        caps.glMap2f,
                        caps.glMap2d,
                        caps.glMapGrid1f,
                        caps.glMapGrid1d,
                        caps.glMapGrid2f,
                        caps.glMapGrid2d,
                        caps.glMateriali,
                        caps.glMaterialf,
                        caps.glMaterialiv,
                        caps.glMaterialfv,
                        caps.glMatrixMode,
                        caps.glMultMatrixf,
                        caps.glMultMatrixd,
                        caps.glFrustum,
                        caps.glNewList,
                        caps.glEndList,
                        caps.glNormal3f,
                        caps.glNormal3b,
                        caps.glNormal3s,
                        caps.glNormal3i,
                        caps.glNormal3d,
                        caps.glNormal3fv,
                        caps.glNormal3bv,
                        caps.glNormal3sv,
                        caps.glNormal3iv,
                        caps.glNormal3dv,
                        caps.glNormalPointer,
                        caps.glOrtho,
                        caps.glPassThrough,
                        caps.glPixelMapfv,
                        caps.glPixelMapusv,
                        caps.glPixelMapuiv,
                        caps.glPixelTransferi,
                        caps.glPixelTransferf,
                        caps.glPixelZoom,
                        caps.glPolygonStipple,
                        caps.glPushAttrib,
                        caps.glPushClientAttrib,
                        caps.glPopAttrib,
                        caps.glPopClientAttrib,
                        caps.glPopMatrix,
                        caps.glPopName,
                        caps.glPrioritizeTextures,
                        caps.glPushMatrix,
                        caps.glPushName,
                        caps.glRasterPos2i,
                        caps.glRasterPos2s,
                        caps.glRasterPos2f,
                        caps.glRasterPos2d,
                        caps.glRasterPos2iv,
                        caps.glRasterPos2sv,
                        caps.glRasterPos2fv,
                        caps.glRasterPos2dv,
                        caps.glRasterPos3i,
                        caps.glRasterPos3s,
                        caps.glRasterPos3f,
                        caps.glRasterPos3d,
                        caps.glRasterPos3iv,
                        caps.glRasterPos3sv,
                        caps.glRasterPos3fv,
                        caps.glRasterPos3dv,
                        caps.glRasterPos4i,
                        caps.glRasterPos4s,
                        caps.glRasterPos4f,
                        caps.glRasterPos4d,
                        caps.glRasterPos4iv,
                        caps.glRasterPos4sv,
                        caps.glRasterPos4fv,
                        caps.glRasterPos4dv,
                        caps.glRecti,
                        caps.glRects,
                        caps.glRectf,
                        caps.glRectd,
                        caps.glRectiv,
                        caps.glRectsv,
                        caps.glRectfv,
                        caps.glRectdv,
                        caps.glRenderMode,
                        caps.glRotatef,
                        caps.glRotated,
                        caps.glScalef,
                        caps.glScaled,
                        caps.glSelectBuffer,
                        caps.glShadeModel,
                        caps.glTexCoord1f,
                        caps.glTexCoord1s,
                        caps.glTexCoord1i,
                        caps.glTexCoord1d,
                        caps.glTexCoord1fv,
                        caps.glTexCoord1sv,
                        caps.glTexCoord1iv,
                        caps.glTexCoord1dv,
                        caps.glTexCoord2f,
                        caps.glTexCoord2s,
                        caps.glTexCoord2i,
                        caps.glTexCoord2d,
                        caps.glTexCoord2fv,
                        caps.glTexCoord2sv,
                        caps.glTexCoord2iv,
                        caps.glTexCoord2dv,
                        caps.glTexCoord3f,
                        caps.glTexCoord3s,
                        caps.glTexCoord3i,
                        caps.glTexCoord3d,
                        caps.glTexCoord3fv,
                        caps.glTexCoord3sv,
                        caps.glTexCoord3iv,
                        caps.glTexCoord3dv,
                        caps.glTexCoord4f,
                        caps.glTexCoord4s,
                        caps.glTexCoord4i,
                        caps.glTexCoord4d,
                        caps.glTexCoord4fv,
                        caps.glTexCoord4sv,
                        caps.glTexCoord4iv,
                        caps.glTexCoord4dv,
                        caps.glTexCoordPointer,
                        caps.glTexEnvi,
                        caps.glTexEnviv,
                        caps.glTexEnvf,
                        caps.glTexEnvfv,
                        caps.glTexGeni,
                        caps.glTexGeniv,
                        caps.glTexGenf,
                        caps.glTexGenfv,
                        caps.glTexGend,
                        caps.glTexGendv,
                        caps.glTranslatef,
                        caps.glTranslated,
                        caps.glVertex2f,
                        caps.glVertex2s,
                        caps.glVertex2i,
                        caps.glVertex2d,
                        caps.glVertex2fv,
                        caps.glVertex2sv,
                        caps.glVertex2iv,
                        caps.glVertex2dv,
                        caps.glVertex3f,
                        caps.glVertex3s,
                        caps.glVertex3i,
                        caps.glVertex3d,
                        caps.glVertex3fv,
                        caps.glVertex3sv,
                        caps.glVertex3iv,
                        caps.glVertex3dv,
                        caps.glVertex4f,
                        caps.glVertex4s,
                        caps.glVertex4i,
                        caps.glVertex4d,
                        caps.glVertex4fv,
                        caps.glVertex4sv,
                        caps.glVertex4iv,
                        caps.glVertex4dv,
                        caps.glVertexPointer
                    )
            )
            && Checks.checkFunctions(
                caps.glEnable,
                caps.glDisable,
                caps.glBindTexture,
                caps.glBlendFunc,
                caps.glClear,
                caps.glClearColor,
                caps.glClearDepth,
                caps.glClearStencil,
                caps.glColorMask,
                caps.glCullFace,
                caps.glDepthFunc,
                caps.glDepthMask,
                caps.glDepthRange,
                extensions.contains("GL_NV_vertex_buffer_unified_memory") ? caps.glDisableClientState : -1L,
                caps.glDrawArrays,
                caps.glDrawBuffer,
                caps.glDrawElements,
                extensions.contains("GL_NV_vertex_buffer_unified_memory") ? caps.glEnableClientState : -1L,
                caps.glFinish,
                caps.glFlush,
                caps.glFrontFace,
                caps.glGenTextures,
                caps.glDeleteTextures,
                caps.glGetBooleanv,
                caps.glGetFloatv,
                caps.glGetIntegerv,
                caps.glGetDoublev,
                caps.glGetError,
                caps.glGetPointerv,
                caps.glGetString,
                caps.glGetTexImage,
                caps.glGetTexLevelParameteriv,
                caps.glGetTexLevelParameterfv,
                caps.glGetTexParameteriv,
                caps.glGetTexParameterfv,
                caps.glHint,
                caps.glIsEnabled,
                caps.glIsTexture,
                caps.glLineWidth,
                caps.glLogicOp,
                caps.glPixelStorei,
                caps.glPixelStoref,
                caps.glPointSize,
                caps.glPolygonMode,
                caps.glPolygonOffset,
                caps.glReadBuffer,
                caps.glReadPixels,
                caps.glScissor,
                caps.glStencilFunc,
                caps.glStencilMask,
                caps.glStencilOp,
                caps.glTexImage1D,
                caps.glTexImage2D,
                caps.glCopyTexImage1D,
                caps.glCopyTexImage2D,
                caps.glCopyTexSubImage1D,
                caps.glCopyTexSubImage2D,
                caps.glTexParameteri,
                caps.glTexParameteriv,
                caps.glTexParameterf,
                caps.glTexParameterfv,
                caps.glTexSubImage1D,
                caps.glTexSubImage2D,
                caps.glViewport
            );
    }

    public static void glEnable(@NativeType("GLenum") int cap) {
        GL11C.glEnable(cap);
    }

    public static void glDisable(@NativeType("GLenum") int cap) {
        GL11C.glDisable(cap);
    }

    public static native void glAccum(@NativeType("GLenum") int op, @NativeType("GLfloat") float value);

    public static native void glAlphaFunc(@NativeType("GLenum") int func, @NativeType("GLfloat") float ref);

    public static native boolean nglAreTexturesResident(int n, long textures, long residences);

    @NativeType("GLboolean")
    public static boolean glAreTexturesResident(@NativeType("GLuint const *") IntBuffer textures, @NativeType("GLboolean *") ByteBuffer residences) {
        if (Checks.CHECKS) {
            Checks.check(residences, textures.remaining());
        }

        return nglAreTexturesResident(textures.remaining(), MemoryUtil.memAddress(textures), MemoryUtil.memAddress(residences));
    }

    @NativeType("GLboolean")
    public static boolean glAreTexturesResident(@NativeType("GLuint const *") int texture, @NativeType("GLboolean *") ByteBuffer residences) {
        if (Checks.CHECKS) {
            Checks.check(residences, 1);
        }

        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            IntBuffer textures = stack.ints(texture);
            return nglAreTexturesResident(1, MemoryUtil.memAddress(textures), MemoryUtil.memAddress(residences));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static native void glArrayElement(@NativeType("GLint") int index);

    public static native void glBegin(@NativeType("GLenum") int mode);

    public static void glBindTexture(@NativeType("GLenum") int target, @NativeType("GLuint") int texture) {
        GL11C.glBindTexture(target, texture);
    }

    public static native void nglBitmap(int width, int height, float xOrig, float yOrig, float xMove, float yMove, long bitmap);

    public static void glBitmap(
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLfloat") float xOrig,
        @NativeType("GLfloat") float yOrig,
        @NativeType("GLfloat") float xMove,
        @NativeType("GLfloat") float yMove,
        @Nullable @NativeType("GLubyte const *") ByteBuffer bitmap
    ) {
        if (Checks.CHECKS) {
            Checks.checkSafe(bitmap, (width + 7 >> 3) * height);
        }

        nglBitmap(width, height, xOrig, yOrig, xMove, yMove, MemoryUtil.memAddressSafe(bitmap));
    }

    public static void glBitmap(
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLfloat") float xOrig,
        @NativeType("GLfloat") float yOrig,
        @NativeType("GLfloat") float xMove,
        @NativeType("GLfloat") float yMove,
        @Nullable @NativeType("GLubyte const *") long bitmap
    ) {
        nglBitmap(width, height, xOrig, yOrig, xMove, yMove, bitmap);
    }

    public static void glBlendFunc(@NativeType("GLenum") int sfactor, @NativeType("GLenum") int dfactor) {
        GL11C.glBlendFunc(sfactor, dfactor);
    }

    public static native void glCallList(@NativeType("GLuint") int list);

    public static native void nglCallLists(int count, int type, long lists);

    public static void glCallLists(@NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer lists) {
        nglCallLists(lists.remaining() / GLChecks.typeToBytes(type), type, MemoryUtil.memAddress(lists));
    }

    public static void glCallLists(@NativeType("void const *") ByteBuffer lists) {
        nglCallLists(lists.remaining(), 5121, MemoryUtil.memAddress(lists));
    }

    public static void glCallLists(@NativeType("void const *") ShortBuffer lists) {
        nglCallLists(lists.remaining(), 5123, MemoryUtil.memAddress(lists));
    }

    public static void glCallLists(@NativeType("void const *") IntBuffer lists) {
        nglCallLists(lists.remaining(), 5125, MemoryUtil.memAddress(lists));
    }

    public static void glClear(@NativeType("GLbitfield") int mask) {
        GL11C.glClear(mask);
    }

    public static native void glClearAccum(
        @NativeType("GLfloat") float red, @NativeType("GLfloat") float green, @NativeType("GLfloat") float blue, @NativeType("GLfloat") float alpha
    );

    public static void glClearColor(
        @NativeType("GLfloat") float red, @NativeType("GLfloat") float green, @NativeType("GLfloat") float blue, @NativeType("GLfloat") float alpha
    ) {
        GL11C.glClearColor(red, green, blue, alpha);
    }

    public static void glClearDepth(@NativeType("GLdouble") double depth) {
        GL11C.glClearDepth(depth);
    }

    public static native void glClearIndex(@NativeType("GLfloat") float index);

    public static void glClearStencil(@NativeType("GLint") int stencil) {
        GL11C.glClearStencil(stencil);
    }

    public static native void nglClipPlane(int plane, long equation);

    public static void glClipPlane(@NativeType("GLenum") int plane, @NativeType("GLdouble const *") DoubleBuffer equation) {
        if (Checks.CHECKS) {
            Checks.check(equation, 4);
        }

        nglClipPlane(plane, MemoryUtil.memAddress(equation));
    }

    public static native void glColor3b(@NativeType("GLbyte") byte red, @NativeType("GLbyte") byte green, @NativeType("GLbyte") byte blue);

    public static native void glColor3s(@NativeType("GLshort") short red, @NativeType("GLshort") short green, @NativeType("GLshort") short blue);

    public static native void glColor3i(@NativeType("GLint") int red, @NativeType("GLint") int green, @NativeType("GLint") int blue);

    public static native void glColor3f(@NativeType("GLfloat") float red, @NativeType("GLfloat") float green, @NativeType("GLfloat") float blue);

    public static native void glColor3d(@NativeType("GLdouble") double red, @NativeType("GLdouble") double green, @NativeType("GLdouble") double blue);

    public static native void glColor3ub(@NativeType("GLubyte") byte red, @NativeType("GLubyte") byte green, @NativeType("GLubyte") byte blue);

    public static native void glColor3us(@NativeType("GLushort") short red, @NativeType("GLushort") short green, @NativeType("GLushort") short blue);

    public static native void glColor3ui(@NativeType("GLint") int red, @NativeType("GLint") int green, @NativeType("GLint") int blue);

    public static native void nglColor3bv(long pointer);

    public static void glColor3bv(@NativeType("GLbyte const *") ByteBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 3);
        }

        nglColor3bv(MemoryUtil.memAddress(colors));
    }

    public static native void nglColor3sv(long pointer);

    public static void glColor3sv(@NativeType("GLshort const *") ShortBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 3);
        }

        nglColor3sv(MemoryUtil.memAddress(colors));
    }

    public static native void nglColor3iv(long pointer);

    public static void glColor3iv(@NativeType("GLint const *") IntBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 3);
        }

        nglColor3iv(MemoryUtil.memAddress(colors));
    }

    public static native void nglColor3fv(long pointer);

    public static void glColor3fv(@NativeType("GLfloat const *") FloatBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 3);
        }

        nglColor3fv(MemoryUtil.memAddress(colors));
    }

    public static native void nglColor3dv(long pointer);

    public static void glColor3dv(@NativeType("GLdouble const *") DoubleBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 3);
        }

        nglColor3dv(MemoryUtil.memAddress(colors));
    }

    public static native void nglColor3ubv(long pointer);

    public static void glColor3ubv(@NativeType("GLubyte const *") ByteBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 3);
        }

        nglColor3ubv(MemoryUtil.memAddress(colors));
    }

    public static native void nglColor3usv(long pointer);

    public static void glColor3usv(@NativeType("GLushort const *") ShortBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 3);
        }

        nglColor3usv(MemoryUtil.memAddress(colors));
    }

    public static native void nglColor3uiv(long pointer);

    public static void glColor3uiv(@NativeType("GLuint const *") IntBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 3);
        }

        nglColor3uiv(MemoryUtil.memAddress(colors));
    }

    public static native void glColor4b(
        @NativeType("GLbyte") byte red, @NativeType("GLbyte") byte green, @NativeType("GLbyte") byte blue, @NativeType("GLbyte") byte alpha
    );

    public static native void glColor4s(
        @NativeType("GLshort") short red, @NativeType("GLshort") short green, @NativeType("GLshort") short blue, @NativeType("GLshort") short alpha
    );

    public static native void glColor4i(
        @NativeType("GLint") int red, @NativeType("GLint") int green, @NativeType("GLint") int blue, @NativeType("GLint") int alpha
    );

    public static native void glColor4f(
        @NativeType("GLfloat") float red, @NativeType("GLfloat") float green, @NativeType("GLfloat") float blue, @NativeType("GLfloat") float alpha
    );

    public static native void glColor4d(
        @NativeType("GLdouble") double red, @NativeType("GLdouble") double green, @NativeType("GLdouble") double blue, @NativeType("GLdouble") double alpha
    );

    public static native void glColor4ub(
        @NativeType("GLubyte") byte red, @NativeType("GLubyte") byte green, @NativeType("GLubyte") byte blue, @NativeType("GLubyte") byte alpha
    );

    public static native void glColor4us(
        @NativeType("GLushort") short red, @NativeType("GLushort") short green, @NativeType("GLushort") short blue, @NativeType("GLushort") short alpha
    );

    public static native void glColor4ui(
        @NativeType("GLint") int red, @NativeType("GLint") int green, @NativeType("GLint") int blue, @NativeType("GLint") int alpha
    );

    public static native void nglColor4bv(long pointer);

    public static void glColor4bv(@NativeType("GLbyte const *") ByteBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 4);
        }

        nglColor4bv(MemoryUtil.memAddress(colors));
    }

    public static native void nglColor4sv(long pointer);

    public static void glColor4sv(@NativeType("GLshort const *") ShortBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 4);
        }

        nglColor4sv(MemoryUtil.memAddress(colors));
    }

    public static native void nglColor4iv(long pointer);

    public static void glColor4iv(@NativeType("GLint const *") IntBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 4);
        }

        nglColor4iv(MemoryUtil.memAddress(colors));
    }

    public static native void nglColor4fv(long pointer);

    public static void glColor4fv(@NativeType("GLfloat const *") FloatBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 4);
        }

        nglColor4fv(MemoryUtil.memAddress(colors));
    }

    public static native void nglColor4dv(long pointer);

    public static void glColor4dv(@NativeType("GLdouble const *") DoubleBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 4);
        }

        nglColor4dv(MemoryUtil.memAddress(colors));
    }

    public static native void nglColor4ubv(long pointer);

    public static void glColor4ubv(@NativeType("GLubyte const *") ByteBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 4);
        }

        nglColor4ubv(MemoryUtil.memAddress(colors));
    }

    public static native void nglColor4usv(long pointer);

    public static void glColor4usv(@NativeType("GLushort const *") ShortBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 4);
        }

        nglColor4usv(MemoryUtil.memAddress(colors));
    }

    public static native void nglColor4uiv(long pointer);

    public static void glColor4uiv(@NativeType("GLuint const *") IntBuffer colors) {
        if (Checks.CHECKS) {
            Checks.check(colors, 4);
        }

        nglColor4uiv(MemoryUtil.memAddress(colors));
    }

    public static void glColorMask(
        @NativeType("GLboolean") boolean red,
        @NativeType("GLboolean") boolean green,
        @NativeType("GLboolean") boolean blue,
        @NativeType("GLboolean") boolean alpha
    ) {
        GL11C.glColorMask(red, green, blue, alpha);
    }

    public static native void glColorMaterial(@NativeType("GLenum") int face, @NativeType("GLenum") int mode);

    public static native void nglColorPointer(int size, int type, int stride, long pointer);

    public static void glColorPointer(
        @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer
    ) {
        nglColorPointer(size, type, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glColorPointer(
        @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer
    ) {
        nglColorPointer(size, type, stride, pointer);
    }

    public static void glColorPointer(
        @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer
    ) {
        nglColorPointer(size, type, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glColorPointer(
        @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer
    ) {
        nglColorPointer(size, type, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glColorPointer(
        @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer
    ) {
        nglColorPointer(size, type, stride, MemoryUtil.memAddress(pointer));
    }

    public static native void glCopyPixels(
        @NativeType("GLint") int x,
        @NativeType("GLint") int y,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int type
    );

    public static void glCullFace(@NativeType("GLenum") int mode) {
        GL11C.glCullFace(mode);
    }

    public static native void glDeleteLists(@NativeType("GLuint") int list, @NativeType("GLsizei") int range);

    public static void glDepthFunc(@NativeType("GLenum") int func) {
        GL11C.glDepthFunc(func);
    }

    public static void glDepthMask(@NativeType("GLboolean") boolean flag) {
        GL11C.glDepthMask(flag);
    }

    public static void glDepthRange(@NativeType("GLdouble") double zNear, @NativeType("GLdouble") double zFar) {
        GL11C.glDepthRange(zNear, zFar);
    }

    public static native void glDisableClientState(@NativeType("GLenum") int cap);

    public static void glDrawArrays(@NativeType("GLenum") int mode, @NativeType("GLint") int first, @NativeType("GLsizei") int count) {
        GL11C.glDrawArrays(mode, first, count);
    }

    public static void glDrawBuffer(@NativeType("GLenum") int buf) {
        GL11C.glDrawBuffer(buf);
    }

    public static void nglDrawElements(int mode, int count, int type, long indices) {
        GL11C.nglDrawElements(mode, count, type, indices);
    }

    public static void glDrawElements(
        @NativeType("GLenum") int mode, @NativeType("GLsizei") int count, @NativeType("GLenum") int type, @NativeType("void const *") long indices
    ) {
        GL11C.glDrawElements(mode, count, type, indices);
    }

    public static void glDrawElements(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer indices) {
        GL11C.glDrawElements(mode, type, indices);
    }

    public static void glDrawElements(@NativeType("GLenum") int mode, @NativeType("void const *") ByteBuffer indices) {
        GL11C.glDrawElements(mode, indices);
    }

    public static void glDrawElements(@NativeType("GLenum") int mode, @NativeType("void const *") ShortBuffer indices) {
        GL11C.glDrawElements(mode, indices);
    }

    public static void glDrawElements(@NativeType("GLenum") int mode, @NativeType("void const *") IntBuffer indices) {
        GL11C.glDrawElements(mode, indices);
    }

    public static native void nglDrawPixels(int width, int height, int format, int type, long pixels);

    public static void glDrawPixels(
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") ByteBuffer pixels
    ) {
        nglDrawPixels(width, height, format, type, MemoryUtil.memAddress(pixels));
    }

    public static void glDrawPixels(
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") long pixels
    ) {
        nglDrawPixels(width, height, format, type, pixels);
    }

    public static void glDrawPixels(
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") ShortBuffer pixels
    ) {
        nglDrawPixels(width, height, format, type, MemoryUtil.memAddress(pixels));
    }

    public static void glDrawPixels(
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") IntBuffer pixels
    ) {
        nglDrawPixels(width, height, format, type, MemoryUtil.memAddress(pixels));
    }

    public static void glDrawPixels(
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") FloatBuffer pixels
    ) {
        nglDrawPixels(width, height, format, type, MemoryUtil.memAddress(pixels));
    }

    public static native void glEdgeFlag(@NativeType("GLboolean") boolean flag);

    public static native void nglEdgeFlagv(long flag);

    public static void glEdgeFlagv(@NativeType("GLboolean const *") ByteBuffer flag) {
        if (Checks.CHECKS) {
            Checks.check(flag, 1);
        }

        nglEdgeFlagv(MemoryUtil.memAddress(flag));
    }

    public static native void nglEdgeFlagPointer(int stride, long pointer);

    public static void glEdgeFlagPointer(@NativeType("GLsizei") int stride, @NativeType("GLboolean const *") ByteBuffer pointer) {
        nglEdgeFlagPointer(stride, MemoryUtil.memAddress(pointer));
    }

    public static void glEdgeFlagPointer(@NativeType("GLsizei") int stride, @NativeType("GLboolean const *") long pointer) {
        nglEdgeFlagPointer(stride, pointer);
    }

    public static native void glEnableClientState(@NativeType("GLenum") int cap);

    public static native void glEnd();

    public static native void glEvalCoord1f(@NativeType("GLfloat") float u);

    public static native void nglEvalCoord1fv(long u);

    public static void glEvalCoord1fv(@NativeType("GLfloat const *") FloatBuffer u) {
        if (Checks.CHECKS) {
            Checks.check(u, 1);
        }

        nglEvalCoord1fv(MemoryUtil.memAddress(u));
    }

    public static native void glEvalCoord1d(@NativeType("GLdouble") double u);

    public static native void nglEvalCoord1dv(long u);

    public static void glEvalCoord1dv(@NativeType("GLdouble const *") DoubleBuffer u) {
        if (Checks.CHECKS) {
            Checks.check(u, 1);
        }

        nglEvalCoord1dv(MemoryUtil.memAddress(u));
    }

    public static native void glEvalCoord2f(@NativeType("GLfloat") float u, @NativeType("GLfloat") float v);

    public static native void nglEvalCoord2fv(long u);

    public static void glEvalCoord2fv(@NativeType("GLfloat const *") FloatBuffer u) {
        if (Checks.CHECKS) {
            Checks.check(u, 2);
        }

        nglEvalCoord2fv(MemoryUtil.memAddress(u));
    }

    public static native void glEvalCoord2d(@NativeType("GLdouble") double u, @NativeType("GLdouble") double v);

    public static native void nglEvalCoord2dv(long u);

    public static void glEvalCoord2dv(@NativeType("GLdouble const *") DoubleBuffer u) {
        if (Checks.CHECKS) {
            Checks.check(u, 2);
        }

        nglEvalCoord2dv(MemoryUtil.memAddress(u));
    }

    public static native void glEvalMesh1(@NativeType("GLenum") int mode, @NativeType("GLint") int i1, @NativeType("GLint") int i2);

    public static native void glEvalMesh2(
        @NativeType("GLenum") int mode,
        @NativeType("GLint") int i1,
        @NativeType("GLint") int i2,
        @NativeType("GLint") int j1,
        @NativeType("GLint") int j2
    );

    public static native void glEvalPoint1(@NativeType("GLint") int i);

    public static native void glEvalPoint2(@NativeType("GLint") int i, @NativeType("GLint") int j);

    public static native void nglFeedbackBuffer(int size, int type, long buffer);

    public static void glFeedbackBuffer(@NativeType("GLenum") int type, @NativeType("GLfloat *") FloatBuffer buffer) {
        nglFeedbackBuffer(buffer.remaining(), type, MemoryUtil.memAddress(buffer));
    }

    public static void glFinish() {
        GL11C.glFinish();
    }

    public static void glFlush() {
        GL11C.glFlush();
    }

    public static native void glFogi(@NativeType("GLenum") int pname, @NativeType("GLint") int param);

    public static native void nglFogiv(int pname, long params);

    public static void glFogiv(@NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 1);
        }

        nglFogiv(pname, MemoryUtil.memAddress(params));
    }

    public static native void glFogf(@NativeType("GLenum") int pname, @NativeType("GLfloat") float param);

    public static native void nglFogfv(int pname, long params);

    public static void glFogfv(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 1);
        }

        nglFogfv(pname, MemoryUtil.memAddress(params));
    }

    public static void glFrontFace(@NativeType("GLenum") int mode) {
        GL11C.glFrontFace(mode);
    }

    @NativeType("GLuint")
    public static native int glGenLists(@NativeType("GLsizei") int range);

    public static void nglGenTextures(int n, long textures) {
        GL11C.nglGenTextures(n, textures);
    }

    public static void glGenTextures(@NativeType("GLuint *") IntBuffer textures) {
        GL11C.glGenTextures(textures);
    }

    @NativeType("void")
    public static int glGenTextures() {
        return GL11C.glGenTextures();
    }

    public static void nglDeleteTextures(int n, long textures) {
        GL11C.nglDeleteTextures(n, textures);
    }

    public static void glDeleteTextures(@NativeType("GLuint const *") IntBuffer textures) {
        GL11C.glDeleteTextures(textures);
    }

    public static void glDeleteTextures(@NativeType("GLuint const *") int texture) {
        GL11C.glDeleteTextures(texture);
    }

    public static native void nglGetClipPlane(int plane, long equation);

    public static void glGetClipPlane(@NativeType("GLenum") int plane, @NativeType("GLdouble *") DoubleBuffer equation) {
        if (Checks.CHECKS) {
            Checks.check(equation, 4);
        }

        nglGetClipPlane(plane, MemoryUtil.memAddress(equation));
    }

    public static void nglGetBooleanv(int pname, long params) {
        GL11C.nglGetBooleanv(pname, params);
    }

    public static void glGetBooleanv(@NativeType("GLenum") int pname, @NativeType("GLboolean *") ByteBuffer params) {
        GL11C.glGetBooleanv(pname, params);
    }

    @NativeType("void")
    public static boolean glGetBoolean(@NativeType("GLenum") int pname) {
        return GL11C.glGetBoolean(pname);
    }

    public static void nglGetFloatv(int pname, long params) {
        GL11C.nglGetFloatv(pname, params);
    }

    public static void glGetFloatv(@NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
        GL11C.glGetFloatv(pname, params);
    }

    @NativeType("void")
    public static float glGetFloat(@NativeType("GLenum") int pname) {
        return GL11C.glGetFloat(pname);
    }

    public static void nglGetIntegerv(int pname, long params) {
        GL11C.nglGetIntegerv(pname, params);
    }

    public static void glGetIntegerv(@NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        GL11C.glGetIntegerv(pname, params);
    }

    @NativeType("void")
    public static int glGetInteger(@NativeType("GLenum") int pname) {
        return GL11C.glGetInteger(pname);
    }

    public static void nglGetDoublev(int pname, long params) {
        GL11C.nglGetDoublev(pname, params);
    }

    public static void glGetDoublev(@NativeType("GLenum") int pname, @NativeType("GLdouble *") DoubleBuffer params) {
        GL11C.glGetDoublev(pname, params);
    }

    @NativeType("void")
    public static double glGetDouble(@NativeType("GLenum") int pname) {
        return GL11C.glGetDouble(pname);
    }

    @NativeType("GLenum")
    public static int glGetError() {
        return GL11C.glGetError();
    }

    public static native void nglGetLightiv(int light, int pname, long params);

    public static void glGetLightiv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 4);
        }

        nglGetLightiv(target, pname, MemoryUtil.memAddress(params));
    }

    @NativeType("void")
    public static int glGetLighti(@NativeType("GLenum") int light, @NativeType("GLenum") int pname) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            IntBuffer params = stack.callocInt(1);
            nglGetLightiv(light, pname, MemoryUtil.memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static native void nglGetLightfv(int light, int pname, long params);

    public static void glGetLightfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 4);
        }

        nglGetLightfv(target, pname, MemoryUtil.memAddress(params));
    }

    @NativeType("void")
    public static float glGetLightf(@NativeType("GLenum") int light, @NativeType("GLenum") int pname) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            FloatBuffer params = stack.callocFloat(1);
            nglGetLightfv(light, pname, MemoryUtil.memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static native void nglGetMapiv(int target, int query, long v);

    public static void glGetMapiv(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLint *") IntBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 4);
        }

        nglGetMapiv(target, query, MemoryUtil.memAddress(v));
    }

    @NativeType("void")
    public static int glGetMapi(@NativeType("GLenum") int target, @NativeType("GLenum") int query) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            IntBuffer v = stack.callocInt(1);
            nglGetMapiv(target, query, MemoryUtil.memAddress(v));
            return v.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static native void nglGetMapfv(int target, int query, long v);

    public static void glGetMapfv(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLfloat *") FloatBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 4);
        }

        nglGetMapfv(target, query, MemoryUtil.memAddress(v));
    }

    @NativeType("void")
    public static float glGetMapf(@NativeType("GLenum") int target, @NativeType("GLenum") int query) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            FloatBuffer v = stack.callocFloat(1);
            nglGetMapfv(target, query, MemoryUtil.memAddress(v));
            return v.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static native void nglGetMapdv(int target, int query, long v);

    public static void glGetMapdv(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLdouble *") DoubleBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 4);
        }

        nglGetMapdv(target, query, MemoryUtil.memAddress(v));
    }

    @NativeType("void")
    public static double glGetMapd(@NativeType("GLenum") int target, @NativeType("GLenum") int query) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            DoubleBuffer v = stack.callocDouble(1);
            nglGetMapdv(target, query, MemoryUtil.memAddress(v));
            return v.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static native void nglGetMaterialiv(int face, int pname, long params);

    public static void glGetMaterialiv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 1);
        }

        nglGetMaterialiv(face, pname, MemoryUtil.memAddress(params));
    }

    public static native void nglGetMaterialfv(int face, int pname, long params);

    public static void glGetMaterialfv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 1);
        }

        nglGetMaterialfv(face, pname, MemoryUtil.memAddress(params));
    }

    public static native void nglGetPixelMapfv(int map, long values);

    public static void glGetPixelMapfv(@NativeType("GLenum") int map, @NativeType("GLfloat *") FloatBuffer values) {
        if (Checks.CHECKS) {
            Checks.check(values, 32);
        }

        nglGetPixelMapfv(map, MemoryUtil.memAddress(values));
    }

    public static void glGetPixelMapfv(@NativeType("GLenum") int map, @NativeType("GLfloat *") long values) {
        nglGetPixelMapfv(map, values);
    }

    public static native void nglGetPixelMapusv(int map, long values);

    public static void glGetPixelMapusv(@NativeType("GLenum") int map, @NativeType("GLushort *") ShortBuffer values) {
        if (Checks.CHECKS) {
            Checks.check(values, 32);
        }

        nglGetPixelMapusv(map, MemoryUtil.memAddress(values));
    }

    public static void glGetPixelMapusv(@NativeType("GLenum") int map, @NativeType("GLushort *") long values) {
        nglGetPixelMapusv(map, values);
    }

    public static native void nglGetPixelMapuiv(int map, long values);

    public static void glGetPixelMapuiv(@NativeType("GLenum") int map, @NativeType("GLuint *") IntBuffer values) {
        if (Checks.CHECKS) {
            Checks.check(values, 32);
        }

        nglGetPixelMapuiv(map, MemoryUtil.memAddress(values));
    }

    public static void glGetPixelMapuiv(@NativeType("GLenum") int map, @NativeType("GLuint *") long values) {
        nglGetPixelMapuiv(map, values);
    }

    public static void nglGetPointerv(int pname, long params) {
        GL11C.nglGetPointerv(pname, params);
    }

    public static void glGetPointerv(@NativeType("GLenum") int pname, @NativeType("void **") PointerBuffer params) {
        GL11C.glGetPointerv(pname, params);
    }

    @NativeType("void")
    public static long glGetPointer(@NativeType("GLenum") int pname) {
        return GL11C.glGetPointer(pname);
    }

    public static native void nglGetPolygonStipple(long mask);

    public static void glGetPolygonStipple(@NativeType("void *") ByteBuffer mask) {
        if (Checks.CHECKS) {
            Checks.check(mask, 128);
        }

        nglGetPolygonStipple(MemoryUtil.memAddress(mask));
    }

    public static void glGetPolygonStipple(@NativeType("void *") long mask) {
        nglGetPolygonStipple(mask);
    }

    public static long nglGetString(int name) {
        return GL11C.nglGetString(name);
    }

    @Nullable
    @NativeType("GLubyte const *")
    public static String glGetString(@NativeType("GLenum") int name) {
        return GL11C.glGetString(name);
    }

    public static native void nglGetTexEnviv(int target, int pname, long params);

    public static void glGetTexEnviv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 1);
        }

        nglGetTexEnviv(target, pname, MemoryUtil.memAddress(params));
    }

    @NativeType("void")
    public static int glGetTexEnvi(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            IntBuffer params = stack.callocInt(1);
            nglGetTexEnviv(target, pname, MemoryUtil.memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static native void nglGetTexEnvfv(int target, int pname, long params);

    public static void glGetTexEnvfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 1);
        }

        nglGetTexEnvfv(target, pname, MemoryUtil.memAddress(params));
    }

    @NativeType("void")
    public static float glGetTexEnvf(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            FloatBuffer params = stack.callocFloat(1);
            nglGetTexEnvfv(target, pname, MemoryUtil.memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static native void nglGetTexGeniv(int coord, int pname, long params);

    public static void glGetTexGeniv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 1);
        }

        nglGetTexGeniv(coord, pname, MemoryUtil.memAddress(params));
    }

    @NativeType("void")
    public static int glGetTexGeni(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            IntBuffer params = stack.callocInt(1);
            nglGetTexGeniv(coord, pname, MemoryUtil.memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static native void nglGetTexGenfv(int coord, int pname, long params);

    public static void glGetTexGenfv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 4);
        }

        nglGetTexGenfv(coord, pname, MemoryUtil.memAddress(params));
    }

    @NativeType("void")
    public static float glGetTexGenf(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            FloatBuffer params = stack.callocFloat(1);
            nglGetTexGenfv(coord, pname, MemoryUtil.memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static native void nglGetTexGendv(int coord, int pname, long params);

    public static void glGetTexGendv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLdouble *") DoubleBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 4);
        }

        nglGetTexGendv(coord, pname, MemoryUtil.memAddress(params));
    }

    @NativeType("void")
    public static double glGetTexGend(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            DoubleBuffer params = stack.callocDouble(1);
            nglGetTexGendv(coord, pname, MemoryUtil.memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static void nglGetTexImage(int target, int level, int format, int type, long pixels) {
        GL11C.nglGetTexImage(target, level, format, type, pixels);
    }

    public static void glGetTexImage(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") ByteBuffer pixels
    ) {
        GL11C.glGetTexImage(target, level, format, type, pixels);
    }

    public static void glGetTexImage(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") long pixels
    ) {
        GL11C.glGetTexImage(target, level, format, type, pixels);
    }

    public static void glGetTexImage(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") ShortBuffer pixels
    ) {
        GL11C.glGetTexImage(target, level, format, type, pixels);
    }

    public static void glGetTexImage(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") IntBuffer pixels
    ) {
        GL11C.glGetTexImage(target, level, format, type, pixels);
    }

    public static void glGetTexImage(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") FloatBuffer pixels
    ) {
        GL11C.glGetTexImage(target, level, format, type, pixels);
    }

    public static void glGetTexImage(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") DoubleBuffer pixels
    ) {
        GL11C.glGetTexImage(target, level, format, type, pixels);
    }

    public static void nglGetTexLevelParameteriv(int target, int level, int pname, long params) {
        GL11C.nglGetTexLevelParameteriv(target, level, pname, params);
    }

    public static void glGetTexLevelParameteriv(
        @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params
    ) {
        GL11C.glGetTexLevelParameteriv(target, level, pname, params);
    }

    @NativeType("void")
    public static int glGetTexLevelParameteri(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname) {
        return GL11C.glGetTexLevelParameteri(target, level, pname);
    }

    public static void nglGetTexLevelParameterfv(int target, int level, int pname, long params) {
        GL11C.nglGetTexLevelParameterfv(target, level, pname, params);
    }

    public static void glGetTexLevelParameterfv(
        @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params
    ) {
        GL11C.glGetTexLevelParameterfv(target, level, pname, params);
    }

    @NativeType("void")
    public static float glGetTexLevelParameterf(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname) {
        return GL11C.glGetTexLevelParameterf(target, level, pname);
    }

    public static void nglGetTexParameteriv(int target, int pname, long params) {
        GL11C.nglGetTexParameteriv(target, pname, params);
    }

    public static void glGetTexParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        GL11C.glGetTexParameteriv(target, pname, params);
    }

    @NativeType("void")
    public static int glGetTexParameteri(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
        return GL11C.glGetTexParameteri(target, pname);
    }

    public static void nglGetTexParameterfv(int target, int pname, long params) {
        GL11C.nglGetTexParameterfv(target, pname, params);
    }

    public static void glGetTexParameterfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
        GL11C.glGetTexParameterfv(target, pname, params);
    }

    @NativeType("void")
    public static float glGetTexParameterf(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
        return GL11C.glGetTexParameterf(target, pname);
    }

    public static void glHint(@NativeType("GLenum") int target, @NativeType("GLenum") int mode) {
        GL11C.glHint(target, mode);
    }

    public static native void glIndexi(@NativeType("GLint") int index);

    public static native void glIndexub(@NativeType("GLubyte") byte index);

    public static native void glIndexs(@NativeType("GLshort") short index);

    public static native void glIndexf(@NativeType("GLfloat") float index);

    public static native void glIndexd(@NativeType("GLdouble") double index);

    public static native void nglIndexiv(long index);

    public static void glIndexiv(@NativeType("GLint const *") IntBuffer index) {
        if (Checks.CHECKS) {
            Checks.check(index, 1);
        }

        nglIndexiv(MemoryUtil.memAddress(index));
    }

    public static native void nglIndexubv(long index);

    public static void glIndexubv(@NativeType("GLubyte const *") ByteBuffer index) {
        if (Checks.CHECKS) {
            Checks.check(index, 1);
        }

        nglIndexubv(MemoryUtil.memAddress(index));
    }

    public static native void nglIndexsv(long index);

    public static void glIndexsv(@NativeType("GLshort const *") ShortBuffer index) {
        if (Checks.CHECKS) {
            Checks.check(index, 1);
        }

        nglIndexsv(MemoryUtil.memAddress(index));
    }

    public static native void nglIndexfv(long index);

    public static void glIndexfv(@NativeType("GLfloat const *") FloatBuffer index) {
        if (Checks.CHECKS) {
            Checks.check(index, 1);
        }

        nglIndexfv(MemoryUtil.memAddress(index));
    }

    public static native void nglIndexdv(long index);

    public static void glIndexdv(@NativeType("GLdouble const *") DoubleBuffer index) {
        if (Checks.CHECKS) {
            Checks.check(index, 1);
        }

        nglIndexdv(MemoryUtil.memAddress(index));
    }

    public static native void glIndexMask(@NativeType("GLuint") int mask);

    public static native void nglIndexPointer(int type, int stride, long pointer);

    public static void glIndexPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
        nglIndexPointer(type, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glIndexPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
        nglIndexPointer(type, stride, pointer);
    }

    public static void glIndexPointer(@NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
        nglIndexPointer(5121, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glIndexPointer(@NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
        nglIndexPointer(5122, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glIndexPointer(@NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
        nglIndexPointer(5124, stride, MemoryUtil.memAddress(pointer));
    }

    public static native void glInitNames();

    public static native void nglInterleavedArrays(int format, int stride, long pointer);

    public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
        nglInterleavedArrays(format, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
        nglInterleavedArrays(format, stride, pointer);
    }

    public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
        nglInterleavedArrays(format, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
        nglInterleavedArrays(format, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer) {
        nglInterleavedArrays(format, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") DoubleBuffer pointer) {
        nglInterleavedArrays(format, stride, MemoryUtil.memAddress(pointer));
    }

    @NativeType("GLboolean")
    public static boolean glIsEnabled(@NativeType("GLenum") int cap) {
        return GL11C.glIsEnabled(cap);
    }

    @NativeType("GLboolean")
    public static native boolean glIsList(@NativeType("GLuint") int list);

    @NativeType("GLboolean")
    public static boolean glIsTexture(@NativeType("GLuint") int texture) {
        return GL11C.glIsTexture(texture);
    }

    public static native void glLightModeli(@NativeType("GLenum") int pname, @NativeType("GLint") int param);

    public static native void glLightModelf(@NativeType("GLenum") int pname, @NativeType("GLfloat") float param);

    public static native void nglLightModeliv(int pname, long params);

    public static void glLightModeliv(@NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 4);
        }

        nglLightModeliv(pname, MemoryUtil.memAddress(params));
    }

    public static native void nglLightModelfv(int pname, long params);

    public static void glLightModelfv(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 4);
        }

        nglLightModelfv(pname, MemoryUtil.memAddress(params));
    }

    public static native void glLighti(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLint") int param);

    public static native void glLightf(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLfloat") float param);

    public static native void nglLightiv(int light, int pname, long params);

    public static void glLightiv(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 4);
        }

        nglLightiv(light, pname, MemoryUtil.memAddress(params));
    }

    public static native void nglLightfv(int light, int pname, long params);

    public static void glLightfv(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 4);
        }

        nglLightfv(light, pname, MemoryUtil.memAddress(params));
    }

    public static native void glLineStipple(@NativeType("GLint") int factor, @NativeType("GLushort") short pattern);

    public static void glLineWidth(@NativeType("GLfloat") float width) {
        GL11C.glLineWidth(width);
    }

    public static native void glListBase(@NativeType("GLuint") int base);

    public static native void nglLoadMatrixf(long matrix);

    public static void glLoadMatrixf(@NativeType("GLfloat const *") FloatBuffer matrix) {
        if (Checks.CHECKS) {
            Checks.check(matrix, 16);
        }

        nglLoadMatrixf(MemoryUtil.memAddress(matrix));
    }

    public static native void nglLoadMatrixd(long matrix);

    public static void glLoadMatrixd(@NativeType("GLdouble const *") DoubleBuffer matrix) {
        if (Checks.CHECKS) {
            Checks.check(matrix, 16);
        }

        nglLoadMatrixd(MemoryUtil.memAddress(matrix));
    }

    public static native void glLoadIdentity();

    public static native void glLoadName(@NativeType("GLuint") int name);

    public static void glLogicOp(@NativeType("GLenum") int opcode) {
        GL11C.glLogicOp(opcode);
    }

    public static native void nglMap1f(int target, float u1, float u2, int stride, int order, long points);

    public static void glMap1f(
        @NativeType("GLenum") int target,
        @NativeType("GLfloat") float u1,
        @NativeType("GLfloat") float u2,
        @NativeType("GLint") int stride,
        @NativeType("GLint") int order,
        @NativeType("GLfloat const *") FloatBuffer points
    ) {
        if (Checks.CHECKS) {
            Checks.check(points, order * stride);
        }

        nglMap1f(target, u1, u2, stride, order, MemoryUtil.memAddress(points));
    }

    public static native void nglMap1d(int target, double u1, double u2, int stride, int order, long points);

    public static void glMap1d(
        @NativeType("GLenum") int target,
        @NativeType("GLdouble") double u1,
        @NativeType("GLdouble") double u2,
        @NativeType("GLint") int stride,
        @NativeType("GLint") int order,
        @NativeType("GLdouble const *") DoubleBuffer points
    ) {
        if (Checks.CHECKS) {
            Checks.check(points, stride * order);
        }

        nglMap1d(target, u1, u2, stride, order, MemoryUtil.memAddress(points));
    }

    public static native void nglMap2f(int target, float u1, float u2, int uStride, int uOrder, float v1, float v2, int vStride, int vOrder, long points);

    public static void glMap2f(
        @NativeType("GLenum") int target,
        @NativeType("GLfloat") float u1,
        @NativeType("GLfloat") float u2,
        @NativeType("GLint") int uStride,
        @NativeType("GLint") int uOrder,
        @NativeType("GLfloat") float v1,
        @NativeType("GLfloat") float v2,
        @NativeType("GLint") int vStride,
        @NativeType("GLint") int vOrder,
        @NativeType("GLfloat const *") FloatBuffer points
    ) {
        if (Checks.CHECKS) {
            Checks.check(points, uStride * uOrder * vStride * vOrder);
        }

        nglMap2f(target, u1, u2, uStride, uOrder, v1, v2, vStride, vOrder, MemoryUtil.memAddress(points));
    }

    public static native void nglMap2d(int target, double u1, double u2, int uStride, int uOrder, double v1, double v2, int vStride, int vOrder, long points);

    public static void glMap2d(
        @NativeType("GLenum") int target,
        @NativeType("GLdouble") double u1,
        @NativeType("GLdouble") double u2,
        @NativeType("GLint") int uStride,
        @NativeType("GLint") int uOrder,
        @NativeType("GLdouble") double v1,
        @NativeType("GLdouble") double v2,
        @NativeType("GLint") int vStride,
        @NativeType("GLint") int vOrder,
        @NativeType("GLdouble const *") DoubleBuffer points
    ) {
        if (Checks.CHECKS) {
            Checks.check(points, uStride * uOrder * vStride * vOrder);
        }

        nglMap2d(target, u1, u2, uStride, uOrder, v1, v2, vStride, vOrder, MemoryUtil.memAddress(points));
    }

    public static native void glMapGrid1f(@NativeType("GLint") int un, @NativeType("GLfloat") float u1, @NativeType("GLfloat") float u2);

    public static native void glMapGrid1d(@NativeType("GLint") int un, @NativeType("GLdouble") double u1, @NativeType("GLdouble") double u2);

    public static native void glMapGrid2f(
        @NativeType("GLint") int un,
        @NativeType("GLfloat") float u1,
        @NativeType("GLfloat") float u2,
        @NativeType("GLint") int vn,
        @NativeType("GLfloat") float v1,
        @NativeType("GLfloat") float v2
    );

    public static native void glMapGrid2d(
        @NativeType("GLint") int un,
        @NativeType("GLdouble") double u1,
        @NativeType("GLdouble") double u2,
        @NativeType("GLint") int vn,
        @NativeType("GLdouble") double v1,
        @NativeType("GLdouble") double v2
    );

    public static native void glMateriali(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLint") int param);

    public static native void glMaterialf(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLfloat") float param);

    public static native void nglMaterialiv(int face, int pname, long params);

    public static void glMaterialiv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 4);
        }

        nglMaterialiv(face, pname, MemoryUtil.memAddress(params));
    }

    public static native void nglMaterialfv(int face, int pname, long params);

    public static void glMaterialfv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 4);
        }

        nglMaterialfv(face, pname, MemoryUtil.memAddress(params));
    }

    public static native void glMatrixMode(@NativeType("GLenum") int mode);

    public static native void nglMultMatrixf(long matrix);

    public static void glMultMatrixf(@NativeType("GLfloat const *") FloatBuffer matrix) {
        if (Checks.CHECKS) {
            Checks.check(matrix, 16);
        }

        nglMultMatrixf(MemoryUtil.memAddress(matrix));
    }

    public static native void nglMultMatrixd(long matrix);

    public static void glMultMatrixd(@NativeType("GLdouble const *") DoubleBuffer matrix) {
        if (Checks.CHECKS) {
            Checks.check(matrix, 16);
        }

        nglMultMatrixd(MemoryUtil.memAddress(matrix));
    }

    public static native void glFrustum(
        @NativeType("GLdouble") double left,
        @NativeType("GLdouble") double right,
        @NativeType("GLdouble") double bottom,
        @NativeType("GLdouble") double top,
        @NativeType("GLdouble") double zNear,
        @NativeType("GLdouble") double zFar
    );

    public static native void glNewList(@NativeType("GLuint") int list, @NativeType("GLenum") int mode);

    public static native void glEndList();

    public static native void glNormal3f(@NativeType("GLfloat") float nx, @NativeType("GLfloat") float ny, @NativeType("GLfloat") float nz);

    public static native void glNormal3b(@NativeType("GLbyte") byte nx, @NativeType("GLbyte") byte ny, @NativeType("GLbyte") byte nz);

    public static native void glNormal3s(@NativeType("GLshort") short nx, @NativeType("GLshort") short ny, @NativeType("GLshort") short nz);

    public static native void glNormal3i(@NativeType("GLint") int nx, @NativeType("GLint") int ny, @NativeType("GLint") int nz);

    public static native void glNormal3d(@NativeType("GLdouble") double nx, @NativeType("GLdouble") double ny, @NativeType("GLdouble") double nz);

    public static native void nglNormal3fv(long normal);

    public static void glNormal3fv(@NativeType("GLfloat const *") FloatBuffer normal) {
        if (Checks.CHECKS) {
            Checks.check(normal, 3);
        }

        nglNormal3fv(MemoryUtil.memAddress(normal));
    }

    public static native void nglNormal3bv(long normal);

    public static void glNormal3bv(@NativeType("GLbyte const *") ByteBuffer normal) {
        if (Checks.CHECKS) {
            Checks.check(normal, 3);
        }

        nglNormal3bv(MemoryUtil.memAddress(normal));
    }

    public static native void nglNormal3sv(long normal);

    public static void glNormal3sv(@NativeType("GLshort const *") ShortBuffer normal) {
        if (Checks.CHECKS) {
            Checks.check(normal, 3);
        }

        nglNormal3sv(MemoryUtil.memAddress(normal));
    }

    public static native void nglNormal3iv(long normal);

    public static void glNormal3iv(@NativeType("GLint const *") IntBuffer normal) {
        if (Checks.CHECKS) {
            Checks.check(normal, 3);
        }

        nglNormal3iv(MemoryUtil.memAddress(normal));
    }

    public static native void nglNormal3dv(long normal);

    public static void glNormal3dv(@NativeType("GLdouble const *") DoubleBuffer normal) {
        if (Checks.CHECKS) {
            Checks.check(normal, 3);
        }

        nglNormal3dv(MemoryUtil.memAddress(normal));
    }

    public static native void nglNormalPointer(int type, int stride, long pointer);

    public static void glNormalPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
        nglNormalPointer(type, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glNormalPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
        nglNormalPointer(type, stride, pointer);
    }

    public static void glNormalPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
        nglNormalPointer(type, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glNormalPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
        nglNormalPointer(type, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glNormalPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer) {
        nglNormalPointer(type, stride, MemoryUtil.memAddress(pointer));
    }

    public static native void glOrtho(
        @NativeType("GLdouble") double left,
        @NativeType("GLdouble") double right,
        @NativeType("GLdouble") double bottom,
        @NativeType("GLdouble") double top,
        @NativeType("GLdouble") double zNear,
        @NativeType("GLdouble") double zFar
    );

    public static native void glPassThrough(@NativeType("GLfloat") float token);

    public static native void nglPixelMapfv(int map, int mapSize, long values);

    public static void glPixelMapfv(@NativeType("GLenum") int map, @NativeType("GLsizei") int mapSize, @NativeType("GLfloat const *") long values) {
        nglPixelMapfv(map, mapSize, values);
    }

    public static void glPixelMapfv(@NativeType("GLenum") int map, @NativeType("GLfloat const *") FloatBuffer values) {
        nglPixelMapfv(map, values.remaining(), MemoryUtil.memAddress(values));
    }

    public static native void nglPixelMapusv(int map, int mapSize, long values);

    public static void glPixelMapusv(@NativeType("GLenum") int map, @NativeType("GLsizei") int mapSize, @NativeType("GLushort const *") long values) {
        nglPixelMapusv(map, mapSize, values);
    }

    public static void glPixelMapusv(@NativeType("GLenum") int map, @NativeType("GLushort const *") ShortBuffer values) {
        nglPixelMapusv(map, values.remaining(), MemoryUtil.memAddress(values));
    }

    public static native void nglPixelMapuiv(int map, int mapSize, long values);

    public static void glPixelMapuiv(@NativeType("GLenum") int map, @NativeType("GLsizei") int mapSize, @NativeType("GLuint const *") long values) {
        nglPixelMapuiv(map, mapSize, values);
    }

    public static void glPixelMapuiv(@NativeType("GLenum") int map, @NativeType("GLuint const *") IntBuffer values) {
        nglPixelMapuiv(map, values.remaining(), MemoryUtil.memAddress(values));
    }

    public static void glPixelStorei(@NativeType("GLenum") int pname, @NativeType("GLint") int param) {
        GL11C.glPixelStorei(pname, param);
    }

    public static void glPixelStoref(@NativeType("GLenum") int pname, @NativeType("GLfloat") float param) {
        GL11C.glPixelStoref(pname, param);
    }

    public static native void glPixelTransferi(@NativeType("GLenum") int pname, @NativeType("GLint") int param);

    public static native void glPixelTransferf(@NativeType("GLenum") int pname, @NativeType("GLfloat") float param);

    public static native void glPixelZoom(@NativeType("GLfloat") float xFactor, @NativeType("GLfloat") float yFactor);

    public static void glPointSize(@NativeType("GLfloat") float size) {
        GL11C.glPointSize(size);
    }

    public static void glPolygonMode(@NativeType("GLenum") int face, @NativeType("GLenum") int mode) {
        GL11C.glPolygonMode(face, mode);
    }

    public static void glPolygonOffset(@NativeType("GLfloat") float factor, @NativeType("GLfloat") float units) {
        GL11C.glPolygonOffset(factor, units);
    }

    public static native void nglPolygonStipple(long pattern);

    public static void glPolygonStipple(@NativeType("GLubyte const *") ByteBuffer pattern) {
        if (Checks.CHECKS) {
            Checks.check(pattern, 128);
        }

        nglPolygonStipple(MemoryUtil.memAddress(pattern));
    }

    public static void glPolygonStipple(@NativeType("GLubyte const *") long pattern) {
        nglPolygonStipple(pattern);
    }

    public static native void glPushAttrib(@NativeType("GLbitfield") int mask);

    public static native void glPushClientAttrib(@NativeType("GLbitfield") int mask);

    public static native void glPopAttrib();

    public static native void glPopClientAttrib();

    public static native void glPopMatrix();

    public static native void glPopName();

    public static native void nglPrioritizeTextures(int count, long textures, long priorities);

    public static void glPrioritizeTextures(@NativeType("GLuint const *") IntBuffer textures, @NativeType("GLfloat const *") FloatBuffer priorities) {
        if (Checks.CHECKS) {
            Checks.check(priorities, textures.remaining());
        }

        nglPrioritizeTextures(textures.remaining(), MemoryUtil.memAddress(textures), MemoryUtil.memAddress(priorities));
    }

    public static native void glPushMatrix();

    public static native void glPushName(@NativeType("GLuint") int name);

    public static native void glRasterPos2i(@NativeType("GLint") int x, @NativeType("GLint") int y);

    public static native void glRasterPos2s(@NativeType("GLshort") short x, @NativeType("GLshort") short y);

    public static native void glRasterPos2f(@NativeType("GLfloat") float x, @NativeType("GLfloat") float y);

    public static native void glRasterPos2d(@NativeType("GLdouble") double x, @NativeType("GLdouble") double y);

    public static native void nglRasterPos2iv(long coords);

    public static void glRasterPos2iv(@NativeType("GLint const *") IntBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 2);
        }

        nglRasterPos2iv(MemoryUtil.memAddress(coords));
    }

    public static native void nglRasterPos2sv(long coords);

    public static void glRasterPos2sv(@NativeType("GLshort const *") ShortBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 2);
        }

        nglRasterPos2sv(MemoryUtil.memAddress(coords));
    }

    public static native void nglRasterPos2fv(long coords);

    public static void glRasterPos2fv(@NativeType("GLfloat const *") FloatBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 2);
        }

        nglRasterPos2fv(MemoryUtil.memAddress(coords));
    }

    public static native void nglRasterPos2dv(long coords);

    public static void glRasterPos2dv(@NativeType("GLdouble const *") DoubleBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 2);
        }

        nglRasterPos2dv(MemoryUtil.memAddress(coords));
    }

    public static native void glRasterPos3i(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLint") int z);

    public static native void glRasterPos3s(@NativeType("GLshort") short x, @NativeType("GLshort") short y, @NativeType("GLshort") short z);

    public static native void glRasterPos3f(@NativeType("GLfloat") float x, @NativeType("GLfloat") float y, @NativeType("GLfloat") float z);

    public static native void glRasterPos3d(@NativeType("GLdouble") double x, @NativeType("GLdouble") double y, @NativeType("GLdouble") double z);

    public static native void nglRasterPos3iv(long coords);

    public static void glRasterPos3iv(@NativeType("GLint const *") IntBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 3);
        }

        nglRasterPos3iv(MemoryUtil.memAddress(coords));
    }

    public static native void nglRasterPos3sv(long coords);

    public static void glRasterPos3sv(@NativeType("GLshort const *") ShortBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 3);
        }

        nglRasterPos3sv(MemoryUtil.memAddress(coords));
    }

    public static native void nglRasterPos3fv(long coords);

    public static void glRasterPos3fv(@NativeType("GLfloat const *") FloatBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 3);
        }

        nglRasterPos3fv(MemoryUtil.memAddress(coords));
    }

    public static native void nglRasterPos3dv(long coords);

    public static void glRasterPos3dv(@NativeType("GLdouble const *") DoubleBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 3);
        }

        nglRasterPos3dv(MemoryUtil.memAddress(coords));
    }

    public static native void glRasterPos4i(
        @NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLint") int z, @NativeType("GLint") int w
    );

    public static native void glRasterPos4s(
        @NativeType("GLshort") short x, @NativeType("GLshort") short y, @NativeType("GLshort") short z, @NativeType("GLshort") short w
    );

    public static native void glRasterPos4f(
        @NativeType("GLfloat") float x, @NativeType("GLfloat") float y, @NativeType("GLfloat") float z, @NativeType("GLfloat") float w
    );

    public static native void glRasterPos4d(
        @NativeType("GLdouble") double x, @NativeType("GLdouble") double y, @NativeType("GLdouble") double z, @NativeType("GLdouble") double w
    );

    public static native void nglRasterPos4iv(long coords);

    public static void glRasterPos4iv(@NativeType("GLint const *") IntBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 4);
        }

        nglRasterPos4iv(MemoryUtil.memAddress(coords));
    }

    public static native void nglRasterPos4sv(long coords);

    public static void glRasterPos4sv(@NativeType("GLshort const *") ShortBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 4);
        }

        nglRasterPos4sv(MemoryUtil.memAddress(coords));
    }

    public static native void nglRasterPos4fv(long coords);

    public static void glRasterPos4fv(@NativeType("GLfloat const *") FloatBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 4);
        }

        nglRasterPos4fv(MemoryUtil.memAddress(coords));
    }

    public static native void nglRasterPos4dv(long coords);

    public static void glRasterPos4dv(@NativeType("GLdouble const *") DoubleBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 4);
        }

        nglRasterPos4dv(MemoryUtil.memAddress(coords));
    }

    public static void glReadBuffer(@NativeType("GLenum") int mode) {
        GL11C.glReadBuffer(mode);
    }

    public static void nglReadPixels(int x, int y, int width, int height, int format, int type, long pixels) {
        GL11C.nglReadPixels(x, y, width, height, format, type, pixels);
    }

    public static void glReadPixels(
        @NativeType("GLint") int x,
        @NativeType("GLint") int y,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") ByteBuffer pixels
    ) {
        GL11C.glReadPixels(x, y, width, height, format, type, pixels);
    }

    public static void glReadPixels(
        @NativeType("GLint") int x,
        @NativeType("GLint") int y,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") long pixels
    ) {
        GL11C.glReadPixels(x, y, width, height, format, type, pixels);
    }

    public static void glReadPixels(
        @NativeType("GLint") int x,
        @NativeType("GLint") int y,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") ShortBuffer pixels
    ) {
        GL11C.glReadPixels(x, y, width, height, format, type, pixels);
    }

    public static void glReadPixels(
        @NativeType("GLint") int x,
        @NativeType("GLint") int y,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") IntBuffer pixels
    ) {
        GL11C.glReadPixels(x, y, width, height, format, type, pixels);
    }

    public static void glReadPixels(
        @NativeType("GLint") int x,
        @NativeType("GLint") int y,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") FloatBuffer pixels
    ) {
        GL11C.glReadPixels(x, y, width, height, format, type, pixels);
    }

    public static native void glRecti(
        @NativeType("GLint") int x1, @NativeType("GLint") int y1, @NativeType("GLint") int x2, @NativeType("GLint") int y2
    );

    public static native void glRects(
        @NativeType("GLshort") short x1, @NativeType("GLshort") short y1, @NativeType("GLshort") short x2, @NativeType("GLshort") short y2
    );

    public static native void glRectf(
        @NativeType("GLfloat") float x1, @NativeType("GLfloat") float y1, @NativeType("GLfloat") float x2, @NativeType("GLfloat") float y2
    );

    public static native void glRectd(
        @NativeType("GLdouble") double x1, @NativeType("GLdouble") double y1, @NativeType("GLdouble") double x2, @NativeType("GLdouble") double y2
    );

    public static native void nglRectiv(long v1, long v2);

    public static void glRectiv(@NativeType("GLint const *") IntBuffer v1, @NativeType("GLint const *") IntBuffer v2) {
        if (Checks.CHECKS) {
            Checks.check(v1, 2);
            Checks.check(v2, 2);
        }

        nglRectiv(MemoryUtil.memAddress(v1), MemoryUtil.memAddress(v2));
    }

    public static native void nglRectsv(long v1, long v2);

    public static void glRectsv(@NativeType("GLshort const *") ShortBuffer v1, @NativeType("GLshort const *") ShortBuffer v2) {
        if (Checks.CHECKS) {
            Checks.check(v1, 2);
            Checks.check(v2, 2);
        }

        nglRectsv(MemoryUtil.memAddress(v1), MemoryUtil.memAddress(v2));
    }

    public static native void nglRectfv(long v1, long v2);

    public static void glRectfv(@NativeType("GLfloat const *") FloatBuffer v1, @NativeType("GLfloat const *") FloatBuffer v2) {
        if (Checks.CHECKS) {
            Checks.check(v1, 2);
            Checks.check(v2, 2);
        }

        nglRectfv(MemoryUtil.memAddress(v1), MemoryUtil.memAddress(v2));
    }

    public static native void nglRectdv(long v1, long v2);

    public static void glRectdv(@NativeType("GLdouble const *") DoubleBuffer v1, @NativeType("GLdouble const *") DoubleBuffer v2) {
        if (Checks.CHECKS) {
            Checks.check(v1, 2);
            Checks.check(v2, 2);
        }

        nglRectdv(MemoryUtil.memAddress(v1), MemoryUtil.memAddress(v2));
    }

    @NativeType("GLint")
    public static native int glRenderMode(@NativeType("GLenum") int mode);

    public static native void glRotatef(
        @NativeType("GLfloat") float angle, @NativeType("GLfloat") float x, @NativeType("GLfloat") float y, @NativeType("GLfloat") float z
    );

    public static native void glRotated(
        @NativeType("GLdouble") double angle, @NativeType("GLdouble") double x, @NativeType("GLdouble") double y, @NativeType("GLdouble") double z
    );

    public static native void glScalef(@NativeType("GLfloat") float x, @NativeType("GLfloat") float y, @NativeType("GLfloat") float z);

    public static native void glScaled(@NativeType("GLdouble") double x, @NativeType("GLdouble") double y, @NativeType("GLdouble") double z);

    public static void glScissor(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height) {
        GL11C.glScissor(x, y, width, height);
    }

    public static native void nglSelectBuffer(int size, long buffer);

    public static void glSelectBuffer(@NativeType("GLuint *") IntBuffer buffer) {
        nglSelectBuffer(buffer.remaining(), MemoryUtil.memAddress(buffer));
    }

    public static native void glShadeModel(@NativeType("GLenum") int mode);

    public static void glStencilFunc(@NativeType("GLenum") int func, @NativeType("GLint") int ref, @NativeType("GLuint") int mask) {
        GL11C.glStencilFunc(func, ref, mask);
    }

    public static void glStencilMask(@NativeType("GLuint") int mask) {
        GL11C.glStencilMask(mask);
    }

    public static void glStencilOp(@NativeType("GLenum") int fail, @NativeType("GLenum") int zFail, @NativeType("GLenum") int zPass) {
        GL11C.glStencilOp(fail, zFail, zPass);
    }

    public static native void glTexCoord1f(@NativeType("GLfloat") float s);

    public static native void glTexCoord1s(@NativeType("GLshort") short s);

    public static native void glTexCoord1i(@NativeType("GLint") int s);

    public static native void glTexCoord1d(@NativeType("GLdouble") double s);

    public static native void nglTexCoord1fv(long coords);

    public static void glTexCoord1fv(@NativeType("GLfloat const *") FloatBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 1);
        }

        nglTexCoord1fv(MemoryUtil.memAddress(coords));
    }

    public static native void nglTexCoord1sv(long coords);

    public static void glTexCoord1sv(@NativeType("GLshort const *") ShortBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 1);
        }

        nglTexCoord1sv(MemoryUtil.memAddress(coords));
    }

    public static native void nglTexCoord1iv(long coords);

    public static void glTexCoord1iv(@NativeType("GLint const *") IntBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 1);
        }

        nglTexCoord1iv(MemoryUtil.memAddress(coords));
    }

    public static native void nglTexCoord1dv(long coords);

    public static void glTexCoord1dv(@NativeType("GLdouble const *") DoubleBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 1);
        }

        nglTexCoord1dv(MemoryUtil.memAddress(coords));
    }

    public static native void glTexCoord2f(@NativeType("GLfloat") float s, @NativeType("GLfloat") float t);

    public static native void glTexCoord2s(@NativeType("GLshort") short s, @NativeType("GLshort") short t);

    public static native void glTexCoord2i(@NativeType("GLint") int s, @NativeType("GLint") int t);

    public static native void glTexCoord2d(@NativeType("GLdouble") double s, @NativeType("GLdouble") double t);

    public static native void nglTexCoord2fv(long coords);

    public static void glTexCoord2fv(@NativeType("GLfloat const *") FloatBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 2);
        }

        nglTexCoord2fv(MemoryUtil.memAddress(coords));
    }

    public static native void nglTexCoord2sv(long coords);

    public static void glTexCoord2sv(@NativeType("GLshort const *") ShortBuffer coords) {
        if (Checks.CHECKS) {
            Checks.check(coords, 2);
        }

        nglTexCoord2sv(MemoryUtil.memAddress(coords));
    }

    public static native void nglTexCoord2iv(long coords);

    public static void glTexCoord2iv(@NativeType("GLint const *") IntBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 2);
        }

        nglTexCoord2iv(MemoryUtil.memAddress(v));
    }

    public static native void nglTexCoord2dv(long v);

    public static void glTexCoord2dv(@NativeType("GLdouble const *") DoubleBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 2);
        }

        nglTexCoord2dv(MemoryUtil.memAddress(v));
    }

    public static native void glTexCoord3f(@NativeType("GLfloat") float s, @NativeType("GLfloat") float t, @NativeType("GLfloat") float r);

    public static native void glTexCoord3s(@NativeType("GLshort") short s, @NativeType("GLshort") short t, @NativeType("GLshort") short r);

    public static native void glTexCoord3i(@NativeType("GLint") int s, @NativeType("GLint") int t, @NativeType("GLint") int r);

    public static native void glTexCoord3d(@NativeType("GLdouble") double s, @NativeType("GLdouble") double t, @NativeType("GLdouble") double r);

    public static native void nglTexCoord3fv(long v);

    public static void glTexCoord3fv(@NativeType("GLfloat const *") FloatBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 3);
        }

        nglTexCoord3fv(MemoryUtil.memAddress(v));
    }

    public static native void nglTexCoord3sv(long v);

    public static void glTexCoord3sv(@NativeType("GLshort const *") ShortBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 3);
        }

        nglTexCoord3sv(MemoryUtil.memAddress(v));
    }

    public static native void nglTexCoord3iv(long v);

    public static void glTexCoord3iv(@NativeType("GLint const *") IntBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 3);
        }

        nglTexCoord3iv(MemoryUtil.memAddress(v));
    }

    public static native void nglTexCoord3dv(long v);

    public static void glTexCoord3dv(@NativeType("GLdouble const *") DoubleBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 3);
        }

        nglTexCoord3dv(MemoryUtil.memAddress(v));
    }

    public static native void glTexCoord4f(
        @NativeType("GLfloat") float s, @NativeType("GLfloat") float t, @NativeType("GLfloat") float r, @NativeType("GLfloat") float q
    );

    public static native void glTexCoord4s(
        @NativeType("GLshort") short s, @NativeType("GLshort") short t, @NativeType("GLshort") short r, @NativeType("GLshort") short q
    );

    public static native void glTexCoord4i(
        @NativeType("GLint") int s, @NativeType("GLint") int t, @NativeType("GLint") int r, @NativeType("GLint") int q
    );

    public static native void glTexCoord4d(
        @NativeType("GLdouble") double s, @NativeType("GLdouble") double t, @NativeType("GLdouble") double r, @NativeType("GLdouble") double q
    );

    public static native void nglTexCoord4fv(long v);

    public static void glTexCoord4fv(@NativeType("GLfloat const *") FloatBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 4);
        }

        nglTexCoord4fv(MemoryUtil.memAddress(v));
    }

    public static native void nglTexCoord4sv(long v);

    public static void glTexCoord4sv(@NativeType("GLshort const *") ShortBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 4);
        }

        nglTexCoord4sv(MemoryUtil.memAddress(v));
    }

    public static native void nglTexCoord4iv(long v);

    public static void glTexCoord4iv(@NativeType("GLint const *") IntBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 4);
        }

        nglTexCoord4iv(MemoryUtil.memAddress(v));
    }

    public static native void nglTexCoord4dv(long v);

    public static void glTexCoord4dv(@NativeType("GLdouble const *") DoubleBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 4);
        }

        nglTexCoord4dv(MemoryUtil.memAddress(v));
    }

    public static native void nglTexCoordPointer(int size, int type, int stride, long pointer);

    public static void glTexCoordPointer(
        @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer
    ) {
        nglTexCoordPointer(size, type, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glTexCoordPointer(
        @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer
    ) {
        nglTexCoordPointer(size, type, stride, pointer);
    }

    public static void glTexCoordPointer(
        @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer
    ) {
        nglTexCoordPointer(size, type, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glTexCoordPointer(
        @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer
    ) {
        nglTexCoordPointer(size, type, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glTexCoordPointer(
        @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer
    ) {
        nglTexCoordPointer(size, type, stride, MemoryUtil.memAddress(pointer));
    }

    public static native void glTexEnvi(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint") int param);

    public static native void nglTexEnviv(int target, int pname, long params);

    public static void glTexEnviv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 4);
        }

        nglTexEnviv(target, pname, MemoryUtil.memAddress(params));
    }

    public static native void glTexEnvf(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat") float param);

    public static native void nglTexEnvfv(int target, int pname, long params);

    public static void glTexEnvfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 4);
        }

        nglTexEnvfv(target, pname, MemoryUtil.memAddress(params));
    }

    public static native void glTexGeni(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLint") int param);

    public static native void nglTexGeniv(int coord, int pname, long params);

    public static void glTexGeniv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 4);
        }

        nglTexGeniv(coord, pname, MemoryUtil.memAddress(params));
    }

    public static native void glTexGenf(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLfloat") float param);

    public static native void nglTexGenfv(int coord, int pname, long params);

    public static void glTexGenfv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 4);
        }

        nglTexGenfv(coord, pname, MemoryUtil.memAddress(params));
    }

    public static native void glTexGend(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLdouble") double param);

    public static native void nglTexGendv(int coord, int pname, long params);

    public static void glTexGendv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLdouble const *") DoubleBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 4);
        }

        nglTexGendv(coord, pname, MemoryUtil.memAddress(params));
    }

    public static void nglTexImage1D(int target, int level, int internalFormat, int width, int border, int format, int type, long pixels) {
        GL11C.nglTexImage1D(target, level, internalFormat, width, border, format, type, pixels);
    }

    public static void glTexImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") ByteBuffer pixels
    ) {
        GL11C.glTexImage1D(target, level, internalFormat, width, border, format, type, pixels);
    }

    public static void glTexImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") long pixels
    ) {
        GL11C.glTexImage1D(target, level, internalFormat, width, border, format, type, pixels);
    }

    public static void glTexImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") ShortBuffer pixels
    ) {
        GL11C.glTexImage1D(target, level, internalFormat, width, border, format, type, pixels);
    }

    public static void glTexImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") IntBuffer pixels
    ) {
        GL11C.glTexImage1D(target, level, internalFormat, width, border, format, type, pixels);
    }

    public static void glTexImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") FloatBuffer pixels
    ) {
        GL11C.glTexImage1D(target, level, internalFormat, width, border, format, type, pixels);
    }

    public static void glTexImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") DoubleBuffer pixels
    ) {
        GL11C.glTexImage1D(target, level, internalFormat, width, border, format, type, pixels);
    }

    public static void nglTexImage2D(int target, int level, int internalFormat, int width, int height, int border, int format, int type, long pixels) {
        GL11C.nglTexImage2D(target, level, internalFormat, width, height, border, format, type, pixels);
    }

    public static void glTexImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") ByteBuffer pixels
    ) {
        GL11C.glTexImage2D(target, level, internalFormat, width, height, border, format, type, pixels);
    }

    public static void glTexImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") long pixels
    ) {
        GL11C.glTexImage2D(target, level, internalFormat, width, height, border, format, type, pixels);
    }

    public static void glTexImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") ShortBuffer pixels
    ) {
        GL11C.glTexImage2D(target, level, internalFormat, width, height, border, format, type, pixels);
    }

    public static void glTexImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") IntBuffer pixels
    ) {
        GL11C.glTexImage2D(target, level, internalFormat, width, height, border, format, type, pixels);
    }

    public static void glTexImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") FloatBuffer pixels
    ) {
        GL11C.glTexImage2D(target, level, internalFormat, width, height, border, format, type, pixels);
    }

    public static void glTexImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") DoubleBuffer pixels
    ) {
        GL11C.glTexImage2D(target, level, internalFormat, width, height, border, format, type, pixels);
    }

    public static void glCopyTexImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLenum") int internalFormat,
        @NativeType("GLint") int x,
        @NativeType("GLint") int y,
        @NativeType("GLsizei") int width,
        @NativeType("GLint") int border
    ) {
        GL11C.glCopyTexImage1D(target, level, internalFormat, x, y, width, border);
    }

    public static void glCopyTexImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLenum") int internalFormat,
        @NativeType("GLint") int x,
        @NativeType("GLint") int y,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLint") int border
    ) {
        GL11C.glCopyTexImage2D(target, level, internalFormat, x, y, width, height, border);
    }

    public static void glCopyTexSubImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xOffset,
        @NativeType("GLint") int x,
        @NativeType("GLint") int y,
        @NativeType("GLsizei") int width
    ) {
        GL11C.glCopyTexSubImage1D(target, level, xOffset, x, y, width);
    }

    public static void glCopyTexSubImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xOffset,
        @NativeType("GLint") int yOffset,
        @NativeType("GLint") int x,
        @NativeType("GLint") int y,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height
    ) {
        GL11C.glCopyTexSubImage2D(target, level, xOffset, yOffset, x, y, width, height);
    }

    public static void glTexParameteri(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint") int param) {
        GL11C.glTexParameteri(target, pname, param);
    }

    public static void nglTexParameteriv(int target, int pname, long params) {
        GL11C.nglTexParameteriv(target, pname, params);
    }

    public static void glTexParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
        GL11C.glTexParameteriv(target, pname, params);
    }

    public static void glTexParameterf(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat") float param) {
        GL11C.glTexParameterf(target, pname, param);
    }

    public static void nglTexParameterfv(int target, int pname, long params) {
        GL11C.nglTexParameterfv(target, pname, params);
    }

    public static void glTexParameterfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
        GL11C.glTexParameterfv(target, pname, params);
    }

    public static void nglTexSubImage1D(int target, int level, int xOffset, int width, int format, int type, long pixels) {
        GL11C.nglTexSubImage1D(target, level, xOffset, width, format, type, pixels);
    }

    public static void glTexSubImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xOffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") ByteBuffer pixels
    ) {
        GL11C.glTexSubImage1D(target, level, xOffset, width, format, type, pixels);
    }

    public static void glTexSubImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xOffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") long pixels
    ) {
        GL11C.glTexSubImage1D(target, level, xOffset, width, format, type, pixels);
    }

    public static void glTexSubImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xOffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") ShortBuffer pixels
    ) {
        GL11C.glTexSubImage1D(target, level, xOffset, width, format, type, pixels);
    }

    public static void glTexSubImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xOffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") IntBuffer pixels
    ) {
        GL11C.glTexSubImage1D(target, level, xOffset, width, format, type, pixels);
    }

    public static void glTexSubImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xOffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") FloatBuffer pixels
    ) {
        GL11C.glTexSubImage1D(target, level, xOffset, width, format, type, pixels);
    }

    public static void glTexSubImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xOffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") DoubleBuffer pixels
    ) {
        GL11C.glTexSubImage1D(target, level, xOffset, width, format, type, pixels);
    }

    public static void nglTexSubImage2D(int target, int level, int xOffset, int yOffset, int width, int height, int format, int type, long pixels) {
        GL11C.nglTexSubImage2D(target, level, xOffset, yOffset, width, height, format, type, pixels);
    }

    public static void glTexSubImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xOffset,
        @NativeType("GLint") int yOffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") ByteBuffer pixels
    ) {
        GL11C.glTexSubImage2D(target, level, xOffset, yOffset, width, height, format, type, pixels);
    }

    public static void glTexSubImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xOffset,
        @NativeType("GLint") int yOffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") long pixels
    ) {
        GL11C.glTexSubImage2D(target, level, xOffset, yOffset, width, height, format, type, pixels);
    }

    public static void glTexSubImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xOffset,
        @NativeType("GLint") int yOffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") ShortBuffer pixels
    ) {
        GL11C.glTexSubImage2D(target, level, xOffset, yOffset, width, height, format, type, pixels);
    }

    public static void glTexSubImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xOffset,
        @NativeType("GLint") int yOffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") IntBuffer pixels
    ) {
        GL11C.glTexSubImage2D(target, level, xOffset, yOffset, width, height, format, type, pixels);
    }

    public static void glTexSubImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xOffset,
        @NativeType("GLint") int yOffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") FloatBuffer pixels
    ) {
        GL11C.glTexSubImage2D(target, level, xOffset, yOffset, width, height, format, type, pixels);
    }

    public static void glTexSubImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xOffset,
        @NativeType("GLint") int yOffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") DoubleBuffer pixels
    ) {
        GL11C.glTexSubImage2D(target, level, xOffset, yOffset, width, height, format, type, pixels);
    }

    public static native void glTranslatef(@NativeType("GLfloat") float x, @NativeType("GLfloat") float y, @NativeType("GLfloat") float z);

    public static native void glTranslated(@NativeType("GLdouble") double x, @NativeType("GLdouble") double y, @NativeType("GLdouble") double z);

    public static native void glVertex2f(@NativeType("GLfloat") float x, @NativeType("GLfloat") float y);

    public static native void glVertex2s(@NativeType("GLshort") short x, @NativeType("GLshort") short y);

    public static native void glVertex2i(@NativeType("GLint") int x, @NativeType("GLint") int y);

    public static native void glVertex2d(@NativeType("GLdouble") double x, @NativeType("GLdouble") double y);

    public static native void nglVertex2fv(long v);

    public static void glVertex2fv(@NativeType("GLfloat const *") FloatBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 2);
        }

        nglVertex2fv(MemoryUtil.memAddress(v));
    }

    public static native void nglVertex2sv(long v);

    public static void glVertex2sv(@NativeType("GLshort const *") ShortBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 2);
        }

        nglVertex2sv(MemoryUtil.memAddress(v));
    }

    public static native void nglVertex2iv(long v);

    public static void glVertex2iv(@NativeType("GLint const *") IntBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 2);
        }

        nglVertex2iv(MemoryUtil.memAddress(v));
    }

    public static native void nglVertex2dv(long v);

    public static void glVertex2dv(@NativeType("GLdouble const *") DoubleBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 2);
        }

        nglVertex2dv(MemoryUtil.memAddress(v));
    }

    public static native void glVertex3f(@NativeType("GLfloat") float x, @NativeType("GLfloat") float y, @NativeType("GLfloat") float z);

    public static native void glVertex3s(@NativeType("GLshort") short x, @NativeType("GLshort") short y, @NativeType("GLshort") short z);

    public static native void glVertex3i(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLint") int z);

    public static native void glVertex3d(@NativeType("GLdouble") double x, @NativeType("GLdouble") double y, @NativeType("GLdouble") double z);

    public static native void nglVertex3fv(long v);

    public static void glVertex3fv(@NativeType("GLfloat const *") FloatBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 3);
        }

        nglVertex3fv(MemoryUtil.memAddress(v));
    }

    public static native void nglVertex3sv(long v);

    public static void glVertex3sv(@NativeType("GLshort const *") ShortBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 3);
        }

        nglVertex3sv(MemoryUtil.memAddress(v));
    }

    public static native void nglVertex3iv(long v);

    public static void glVertex3iv(@NativeType("GLint const *") IntBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 3);
        }

        nglVertex3iv(MemoryUtil.memAddress(v));
    }

    public static native void nglVertex3dv(long v);

    public static void glVertex3dv(@NativeType("GLdouble const *") DoubleBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 3);
        }

        nglVertex3dv(MemoryUtil.memAddress(v));
    }

    public static native void glVertex4f(
        @NativeType("GLfloat") float x, @NativeType("GLfloat") float y, @NativeType("GLfloat") float z, @NativeType("GLfloat") float w
    );

    public static native void glVertex4s(
        @NativeType("GLshort") short x, @NativeType("GLshort") short y, @NativeType("GLshort") short z, @NativeType("GLshort") short w
    );

    public static native void glVertex4i(
        @NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLint") int z, @NativeType("GLint") int w
    );

    public static native void glVertex4d(
        @NativeType("GLdouble") double x, @NativeType("GLdouble") double y, @NativeType("GLdouble") double z, @NativeType("GLdouble") double w
    );

    public static native void nglVertex4fv(long v);

    public static void glVertex4fv(@NativeType("GLfloat const *") FloatBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 4);
        }

        nglVertex4fv(MemoryUtil.memAddress(v));
    }

    public static native void nglVertex4sv(long v);

    public static void glVertex4sv(@NativeType("GLshort const *") ShortBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 4);
        }

        nglVertex4sv(MemoryUtil.memAddress(v));
    }

    public static native void nglVertex4iv(long v);

    public static void glVertex4iv(@NativeType("GLint const *") IntBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 4);
        }

        nglVertex4iv(MemoryUtil.memAddress(v));
    }

    public static native void nglVertex4dv(long v);

    public static void glVertex4dv(@NativeType("GLdouble const *") DoubleBuffer v) {
        if (Checks.CHECKS) {
            Checks.check(v, 4);
        }

        nglVertex4dv(MemoryUtil.memAddress(v));
    }

    public static native void nglVertexPointer(int size, int type, int stride, long pointer);

    public static void glVertexPointer(
        @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer
    ) {
        nglVertexPointer(size, type, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glVertexPointer(
        @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer
    ) {
        nglVertexPointer(size, type, stride, pointer);
    }

    public static void glVertexPointer(
        @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer
    ) {
        nglVertexPointer(size, type, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glVertexPointer(
        @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer
    ) {
        nglVertexPointer(size, type, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glVertexPointer(
        @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer
    ) {
        nglVertexPointer(size, type, stride, MemoryUtil.memAddress(pointer));
    }

    public static void glViewport(
        @NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height
    ) {
        GL11C.glViewport(x, y, width, height);
    }

    @NativeType("GLboolean")
    public static boolean glAreTexturesResident(@NativeType("GLuint const *") int[] textures, @NativeType("GLboolean *") ByteBuffer residences) {
        long functionAddress = GL.getICD().glAreTexturesResident;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(residences, textures.length);
        }

        return JNI.callPPZ(textures.length, textures, MemoryUtil.memAddress(residences), functionAddress);
    }

    public static void glClipPlane(@NativeType("GLenum") int plane, @NativeType("GLdouble const *") double[] equation) {
        long functionAddress = GL.getICD().glClipPlane;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(equation, 4);
        }

        JNI.callPV(plane, equation, functionAddress);
    }

    public static void glColor3sv(@NativeType("GLshort const *") short[] v) {
        long functionAddress = GL.getICD().glColor3sv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 3);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glColor3iv(@NativeType("GLint const *") int[] v) {
        long functionAddress = GL.getICD().glColor3iv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 3);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glColor3fv(@NativeType("GLfloat const *") float[] v) {
        long functionAddress = GL.getICD().glColor3fv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 3);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glColor3dv(@NativeType("GLdouble const *") double[] v) {
        long functionAddress = GL.getICD().glColor3dv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 3);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glColor3usv(@NativeType("GLushort const *") short[] v) {
        long functionAddress = GL.getICD().glColor3usv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 3);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glColor3uiv(@NativeType("GLuint const *") int[] v) {
        long functionAddress = GL.getICD().glColor3uiv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 3);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glColor4sv(@NativeType("GLshort const *") short[] v) {
        long functionAddress = GL.getICD().glColor4sv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 4);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glColor4iv(@NativeType("GLint const *") int[] v) {
        long functionAddress = GL.getICD().glColor4iv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 4);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glColor4fv(@NativeType("GLfloat const *") float[] v) {
        long functionAddress = GL.getICD().glColor4fv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 4);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glColor4dv(@NativeType("GLdouble const *") double[] v) {
        long functionAddress = GL.getICD().glColor4dv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 4);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glColor4usv(@NativeType("GLushort const *") short[] v) {
        long functionAddress = GL.getICD().glColor4usv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 4);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glColor4uiv(@NativeType("GLuint const *") int[] v) {
        long functionAddress = GL.getICD().glColor4uiv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 4);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glDrawPixels(
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") short[] pixels
    ) {
        long functionAddress = GL.getICD().glDrawPixels;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(width, height, format, type, pixels, functionAddress);
    }

    public static void glDrawPixels(
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") int[] pixels
    ) {
        long functionAddress = GL.getICD().glDrawPixels;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(width, height, format, type, pixels, functionAddress);
    }

    public static void glDrawPixels(
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") float[] pixels
    ) {
        long functionAddress = GL.getICD().glDrawPixels;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(width, height, format, type, pixels, functionAddress);
    }

    public static void glEvalCoord1fv(@NativeType("GLfloat const *") float[] u) {
        long functionAddress = GL.getICD().glEvalCoord1fv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(u, 1);
        }

        JNI.callPV(u, functionAddress);
    }

    public static void glEvalCoord1dv(@NativeType("GLdouble const *") double[] u) {
        long functionAddress = GL.getICD().glEvalCoord1dv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(u, 1);
        }

        JNI.callPV(u, functionAddress);
    }

    public static void glEvalCoord2fv(@NativeType("GLfloat const *") float[] u) {
        long functionAddress = GL.getICD().glEvalCoord2fv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(u, 2);
        }

        JNI.callPV(u, functionAddress);
    }

    public static void glEvalCoord2dv(@NativeType("GLdouble const *") double[] u) {
        long functionAddress = GL.getICD().glEvalCoord2dv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(u, 2);
        }

        JNI.callPV(u, functionAddress);
    }

    public static void glFeedbackBuffer(@NativeType("GLenum") int type, @NativeType("GLfloat *") float[] buffer) {
        long functionAddress = GL.getICD().glFeedbackBuffer;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(buffer.length, type, buffer, functionAddress);
    }

    public static void glFogiv(@NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
        long functionAddress = GL.getICD().glFogiv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 1);
        }

        JNI.callPV(pname, params, functionAddress);
    }

    public static void glFogfv(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
        long functionAddress = GL.getICD().glFogfv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 1);
        }

        JNI.callPV(pname, params, functionAddress);
    }

    public static void glGenTextures(@NativeType("GLuint *") int[] textures) {
        GL11C.glGenTextures(textures);
    }

    public static void glDeleteTextures(@NativeType("GLuint const *") int[] textures) {
        GL11C.glDeleteTextures(textures);
    }

    public static void glGetClipPlane(@NativeType("GLenum") int plane, @NativeType("GLdouble *") double[] equation) {
        long functionAddress = GL.getICD().glGetClipPlane;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(equation, 4);
        }

        JNI.callPV(plane, equation, functionAddress);
    }

    public static void glGetFloatv(@NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
        GL11C.glGetFloatv(pname, params);
    }

    public static void glGetIntegerv(@NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
        GL11C.glGetIntegerv(pname, params);
    }

    public static void glGetDoublev(@NativeType("GLenum") int pname, @NativeType("GLdouble *") double[] params) {
        GL11C.glGetDoublev(pname, params);
    }

    public static void glGetLightiv(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
        long functionAddress = GL.getICD().glGetLightiv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 4);
        }

        JNI.callPV(light, pname, params, functionAddress);
    }

    public static void glGetLightfv(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
        long functionAddress = GL.getICD().glGetLightfv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 4);
        }

        JNI.callPV(light, pname, params, functionAddress);
    }

    public static void glGetMapiv(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLint *") int[] v) {
        long functionAddress = GL.getICD().glGetMapiv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 4);
        }

        JNI.callPV(target, query, v, functionAddress);
    }

    public static void glGetMapfv(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLfloat *") float[] v) {
        long functionAddress = GL.getICD().glGetMapfv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 4);
        }

        JNI.callPV(target, query, v, functionAddress);
    }

    public static void glGetMapdv(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLdouble *") double[] v) {
        long functionAddress = GL.getICD().glGetMapdv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 4);
        }

        JNI.callPV(target, query, v, functionAddress);
    }

    public static void glGetMaterialiv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
        long functionAddress = GL.getICD().glGetMaterialiv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 1);
        }

        JNI.callPV(face, pname, params, functionAddress);
    }

    public static void glGetMaterialfv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
        long functionAddress = GL.getICD().glGetMaterialfv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 1);
        }

        JNI.callPV(face, pname, params, functionAddress);
    }

    public static void glGetPixelMapfv(@NativeType("GLenum") int map, @NativeType("GLfloat *") float[] values) {
        long functionAddress = GL.getICD().glGetPixelMapfv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(values, 32);
        }

        JNI.callPV(map, values, functionAddress);
    }

    public static void glGetPixelMapusv(@NativeType("GLenum") int map, @NativeType("GLushort *") short[] values) {
        long functionAddress = GL.getICD().glGetPixelMapusv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(values, 32);
        }

        JNI.callPV(map, values, functionAddress);
    }

    public static void glGetPixelMapuiv(@NativeType("GLenum") int map, @NativeType("GLuint *") int[] values) {
        long functionAddress = GL.getICD().glGetPixelMapuiv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(values, 32);
        }

        JNI.callPV(map, values, functionAddress);
    }

    public static void glGetTexEnviv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
        long functionAddress = GL.getICD().glGetTexEnviv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 1);
        }

        JNI.callPV(target, pname, params, functionAddress);
    }

    public static void glGetTexEnvfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
        long functionAddress = GL.getICD().glGetTexEnvfv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 1);
        }

        JNI.callPV(target, pname, params, functionAddress);
    }

    public static void glGetTexGeniv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
        long functionAddress = GL.getICD().glGetTexGeniv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 1);
        }

        JNI.callPV(coord, pname, params, functionAddress);
    }

    public static void glGetTexGenfv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
        long functionAddress = GL.getICD().glGetTexGenfv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 4);
        }

        JNI.callPV(coord, pname, params, functionAddress);
    }

    public static void glGetTexGendv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLdouble *") double[] params) {
        long functionAddress = GL.getICD().glGetTexGendv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 4);
        }

        JNI.callPV(coord, pname, params, functionAddress);
    }

    public static void glGetTexImage(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") short[] pixels
    ) {
        GL11C.glGetTexImage(target, level, format, type, pixels);
    }

    public static void glGetTexImage(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") int[] pixels
    ) {
        GL11C.glGetTexImage(target, level, format, type, pixels);
    }

    public static void glGetTexImage(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") float[] pixels
    ) {
        GL11C.glGetTexImage(target, level, format, type, pixels);
    }

    public static void glGetTexImage(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") double[] pixels
    ) {
        GL11C.glGetTexImage(target, level, format, type, pixels);
    }

    public static void glGetTexLevelParameteriv(
        @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params
    ) {
        GL11C.glGetTexLevelParameteriv(target, level, pname, params);
    }

    public static void glGetTexLevelParameterfv(
        @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params
    ) {
        GL11C.glGetTexLevelParameterfv(target, level, pname, params);
    }

    public static void glGetTexParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
        GL11C.glGetTexParameteriv(target, pname, params);
    }

    public static void glGetTexParameterfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
        GL11C.glGetTexParameterfv(target, pname, params);
    }

    public static void glIndexiv(@NativeType("GLint const *") int[] c) {
        long functionAddress = GL.getICD().glIndexiv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(c, 1);
        }

        JNI.callPV(c, functionAddress);
    }

    public static void glIndexsv(@NativeType("GLshort const *") short[] c) {
        long functionAddress = GL.getICD().glIndexsv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(c, 1);
        }

        JNI.callPV(c, functionAddress);
    }

    public static void glIndexfv(@NativeType("GLfloat const *") float[] c) {
        long functionAddress = GL.getICD().glIndexfv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(c, 1);
        }

        JNI.callPV(c, functionAddress);
    }

    public static void glIndexdv(@NativeType("GLdouble const *") double[] c) {
        long functionAddress = GL.getICD().glIndexdv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(c, 1);
        }

        JNI.callPV(c, functionAddress);
    }

    public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") short[] pointer) {
        long functionAddress = GL.getICD().glInterleavedArrays;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(format, stride, pointer, functionAddress);
    }

    public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") int[] pointer) {
        long functionAddress = GL.getICD().glInterleavedArrays;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(format, stride, pointer, functionAddress);
    }

    public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") float[] pointer) {
        long functionAddress = GL.getICD().glInterleavedArrays;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(format, stride, pointer, functionAddress);
    }

    public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") double[] pointer) {
        long functionAddress = GL.getICD().glInterleavedArrays;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(format, stride, pointer, functionAddress);
    }

    public static void glLightModeliv(@NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
        long functionAddress = GL.getICD().glLightModeliv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 4);
        }

        JNI.callPV(pname, params, functionAddress);
    }

    public static void glLightModelfv(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
        long functionAddress = GL.getICD().glLightModelfv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 4);
        }

        JNI.callPV(pname, params, functionAddress);
    }

    public static void glLightiv(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
        long functionAddress = GL.getICD().glLightiv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 4);
        }

        JNI.callPV(light, pname, params, functionAddress);
    }

    public static void glLightfv(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
        long functionAddress = GL.getICD().glLightfv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 4);
        }

        JNI.callPV(light, pname, params, functionAddress);
    }

    public static void glLoadMatrixf(@NativeType("GLfloat const *") float[] m) {
        long functionAddress = GL.getICD().glLoadMatrixf;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(m, 16);
        }

        JNI.callPV(m, functionAddress);
    }

    public static void glLoadMatrixd(@NativeType("GLdouble const *") double[] m) {
        long functionAddress = GL.getICD().glLoadMatrixd;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(m, 16);
        }

        JNI.callPV(m, functionAddress);
    }

    public static void glMap1f(
        @NativeType("GLenum") int target,
        @NativeType("GLfloat") float u1,
        @NativeType("GLfloat") float u2,
        @NativeType("GLint") int stride,
        @NativeType("GLint") int order,
        @NativeType("GLfloat const *") float[] points
    ) {
        long functionAddress = GL.getICD().glMap1f;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(points, order * stride);
        }

        JNI.callPV(target, u1, u2, stride, order, points, functionAddress);
    }

    public static void glMap1d(
        @NativeType("GLenum") int target,
        @NativeType("GLdouble") double u1,
        @NativeType("GLdouble") double u2,
        @NativeType("GLint") int stride,
        @NativeType("GLint") int order,
        @NativeType("GLdouble const *") double[] points
    ) {
        long functionAddress = GL.getICD().glMap1d;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(points, stride * order);
        }

        JNI.callPV(target, u1, u2, stride, order, points, functionAddress);
    }

    public static void glMap2f(
        @NativeType("GLenum") int target,
        @NativeType("GLfloat") float u1,
        @NativeType("GLfloat") float u2,
        @NativeType("GLint") int ustride,
        @NativeType("GLint") int uorder,
        @NativeType("GLfloat") float v1,
        @NativeType("GLfloat") float v2,
        @NativeType("GLint") int vstride,
        @NativeType("GLint") int vorder,
        @NativeType("GLfloat const *") float[] points
    ) {
        long functionAddress = GL.getICD().glMap2f;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(points, ustride * uorder * vstride * vorder);
        }

        JNI.callPV(target, u1, u2, ustride, uorder, v1, v2, vstride, vorder, points, functionAddress);
    }

    public static void glMap2d(
        @NativeType("GLenum") int target,
        @NativeType("GLdouble") double u1,
        @NativeType("GLdouble") double u2,
        @NativeType("GLint") int ustride,
        @NativeType("GLint") int uorder,
        @NativeType("GLdouble") double v1,
        @NativeType("GLdouble") double v2,
        @NativeType("GLint") int vstride,
        @NativeType("GLint") int vorder,
        @NativeType("GLdouble const *") double[] points
    ) {
        long functionAddress = GL.getICD().glMap2d;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(points, ustride * uorder * vstride * vorder);
        }

        JNI.callPV(target, u1, u2, ustride, uorder, v1, v2, vstride, vorder, points, functionAddress);
    }

    public static void glMaterialiv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
        long functionAddress = GL.getICD().glMaterialiv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 4);
        }

        JNI.callPV(face, pname, params, functionAddress);
    }

    public static void glMaterialfv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
        long functionAddress = GL.getICD().glMaterialfv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 4);
        }

        JNI.callPV(face, pname, params, functionAddress);
    }

    public static void glMultMatrixf(@NativeType("GLfloat const *") float[] m) {
        long functionAddress = GL.getICD().glMultMatrixf;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(m, 16);
        }

        JNI.callPV(m, functionAddress);
    }

    public static void glMultMatrixd(@NativeType("GLdouble const *") double[] m) {
        long functionAddress = GL.getICD().glMultMatrixd;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(m, 16);
        }

        JNI.callPV(m, functionAddress);
    }

    public static void glNormal3fv(@NativeType("GLfloat const *") float[] v) {
        long functionAddress = GL.getICD().glNormal3fv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 3);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glNormal3sv(@NativeType("GLshort const *") short[] v) {
        long functionAddress = GL.getICD().glNormal3sv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 3);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glNormal3iv(@NativeType("GLint const *") int[] v) {
        long functionAddress = GL.getICD().glNormal3iv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 3);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glNormal3dv(@NativeType("GLdouble const *") double[] v) {
        long functionAddress = GL.getICD().glNormal3dv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 3);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glPixelMapfv(@NativeType("GLenum") int map, @NativeType("GLfloat const *") float[] values) {
        long functionAddress = GL.getICD().glPixelMapfv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(map, values.length, values, functionAddress);
    }

    public static void glPixelMapusv(@NativeType("GLenum") int map, @NativeType("GLushort const *") short[] values) {
        long functionAddress = GL.getICD().glPixelMapusv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(map, values.length, values, functionAddress);
    }

    public static void glPixelMapuiv(@NativeType("GLenum") int map, @NativeType("GLuint const *") int[] values) {
        long functionAddress = GL.getICD().glPixelMapuiv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(map, values.length, values, functionAddress);
    }

    public static void glPrioritizeTextures(@NativeType("GLuint const *") int[] textures, @NativeType("GLfloat const *") float[] priorities) {
        long functionAddress = GL.getICD().glPrioritizeTextures;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(priorities, textures.length);
        }

        JNI.callPPV(textures.length, textures, priorities, functionAddress);
    }

    public static void glRasterPos2iv(@NativeType("GLint const *") int[] coords) {
        long functionAddress = GL.getICD().glRasterPos2iv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(coords, 2);
        }

        JNI.callPV(coords, functionAddress);
    }

    public static void glRasterPos2sv(@NativeType("GLshort const *") short[] coords) {
        long functionAddress = GL.getICD().glRasterPos2sv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(coords, 2);
        }

        JNI.callPV(coords, functionAddress);
    }

    public static void glRasterPos2fv(@NativeType("GLfloat const *") float[] coords) {
        long functionAddress = GL.getICD().glRasterPos2fv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(coords, 2);
        }

        JNI.callPV(coords, functionAddress);
    }

    public static void glRasterPos2dv(@NativeType("GLdouble const *") double[] coords) {
        long functionAddress = GL.getICD().glRasterPos2dv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(coords, 2);
        }

        JNI.callPV(coords, functionAddress);
    }

    public static void glRasterPos3iv(@NativeType("GLint const *") int[] coords) {
        long functionAddress = GL.getICD().glRasterPos3iv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(coords, 3);
        }

        JNI.callPV(coords, functionAddress);
    }

    public static void glRasterPos3sv(@NativeType("GLshort const *") short[] coords) {
        long functionAddress = GL.getICD().glRasterPos3sv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(coords, 3);
        }

        JNI.callPV(coords, functionAddress);
    }

    public static void glRasterPos3fv(@NativeType("GLfloat const *") float[] coords) {
        long functionAddress = GL.getICD().glRasterPos3fv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(coords, 3);
        }

        JNI.callPV(coords, functionAddress);
    }

    public static void glRasterPos3dv(@NativeType("GLdouble const *") double[] coords) {
        long functionAddress = GL.getICD().glRasterPos3dv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(coords, 3);
        }

        JNI.callPV(coords, functionAddress);
    }

    public static void glRasterPos4iv(@NativeType("GLint const *") int[] coords) {
        long functionAddress = GL.getICD().glRasterPos4iv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(coords, 4);
        }

        JNI.callPV(coords, functionAddress);
    }

    public static void glRasterPos4sv(@NativeType("GLshort const *") short[] coords) {
        long functionAddress = GL.getICD().glRasterPos4sv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(coords, 4);
        }

        JNI.callPV(coords, functionAddress);
    }

    public static void glRasterPos4fv(@NativeType("GLfloat const *") float[] coords) {
        long functionAddress = GL.getICD().glRasterPos4fv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(coords, 4);
        }

        JNI.callPV(coords, functionAddress);
    }

    public static void glRasterPos4dv(@NativeType("GLdouble const *") double[] coords) {
        long functionAddress = GL.getICD().glRasterPos4dv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(coords, 4);
        }

        JNI.callPV(coords, functionAddress);
    }

    public static void glReadPixels(
        @NativeType("GLint") int x,
        @NativeType("GLint") int y,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") short[] pixels
    ) {
        GL11C.glReadPixels(x, y, width, height, format, type, pixels);
    }

    public static void glReadPixels(
        @NativeType("GLint") int x,
        @NativeType("GLint") int y,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") int[] pixels
    ) {
        GL11C.glReadPixels(x, y, width, height, format, type, pixels);
    }

    public static void glReadPixels(
        @NativeType("GLint") int x,
        @NativeType("GLint") int y,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void *") float[] pixels
    ) {
        GL11C.glReadPixels(x, y, width, height, format, type, pixels);
    }

    public static void glRectiv(@NativeType("GLint const *") int[] v1, @NativeType("GLint const *") int[] v2) {
        long functionAddress = GL.getICD().glRectiv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v1, 2);
            Checks.check(v2, 2);
        }

        JNI.callPPV(v1, v2, functionAddress);
    }

    public static void glRectsv(@NativeType("GLshort const *") short[] v1, @NativeType("GLshort const *") short[] v2) {
        long functionAddress = GL.getICD().glRectsv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v1, 2);
            Checks.check(v2, 2);
        }

        JNI.callPPV(v1, v2, functionAddress);
    }

    public static void glRectfv(@NativeType("GLfloat const *") float[] v1, @NativeType("GLfloat const *") float[] v2) {
        long functionAddress = GL.getICD().glRectfv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v1, 2);
            Checks.check(v2, 2);
        }

        JNI.callPPV(v1, v2, functionAddress);
    }

    public static void glRectdv(@NativeType("GLdouble const *") double[] v1, @NativeType("GLdouble const *") double[] v2) {
        long functionAddress = GL.getICD().glRectdv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v1, 2);
            Checks.check(v2, 2);
        }

        JNI.callPPV(v1, v2, functionAddress);
    }

    public static void glSelectBuffer(@NativeType("GLuint *") int[] buffer) {
        long functionAddress = GL.getICD().glSelectBuffer;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(buffer.length, buffer, functionAddress);
    }

    public static void glTexCoord1fv(@NativeType("GLfloat const *") float[] v) {
        long functionAddress = GL.getICD().glTexCoord1fv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 1);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexCoord1sv(@NativeType("GLshort const *") short[] v) {
        long functionAddress = GL.getICD().glTexCoord1sv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 1);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexCoord1iv(@NativeType("GLint const *") int[] v) {
        long functionAddress = GL.getICD().glTexCoord1iv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 1);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexCoord1dv(@NativeType("GLdouble const *") double[] v) {
        long functionAddress = GL.getICD().glTexCoord1dv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 1);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexCoord2fv(@NativeType("GLfloat const *") float[] v) {
        long functionAddress = GL.getICD().glTexCoord2fv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 2);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexCoord2sv(@NativeType("GLshort const *") short[] v) {
        long functionAddress = GL.getICD().glTexCoord2sv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 2);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexCoord2iv(@NativeType("GLint const *") int[] v) {
        long functionAddress = GL.getICD().glTexCoord2iv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 2);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexCoord2dv(@NativeType("GLdouble const *") double[] v) {
        long functionAddress = GL.getICD().glTexCoord2dv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 2);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexCoord3fv(@NativeType("GLfloat const *") float[] v) {
        long functionAddress = GL.getICD().glTexCoord3fv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 3);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexCoord3sv(@NativeType("GLshort const *") short[] v) {
        long functionAddress = GL.getICD().glTexCoord3sv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 3);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexCoord3iv(@NativeType("GLint const *") int[] v) {
        long functionAddress = GL.getICD().glTexCoord3iv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 3);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexCoord3dv(@NativeType("GLdouble const *") double[] v) {
        long functionAddress = GL.getICD().glTexCoord3dv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 3);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexCoord4fv(@NativeType("GLfloat const *") float[] v) {
        long functionAddress = GL.getICD().glTexCoord4fv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 4);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexCoord4sv(@NativeType("GLshort const *") short[] v) {
        long functionAddress = GL.getICD().glTexCoord4sv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 4);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexCoord4iv(@NativeType("GLint const *") int[] v) {
        long functionAddress = GL.getICD().glTexCoord4iv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 4);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexCoord4dv(@NativeType("GLdouble const *") double[] v) {
        long functionAddress = GL.getICD().glTexCoord4dv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(v, 4);
        }

        JNI.callPV(v, functionAddress);
    }

    public static void glTexEnviv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
        long functionAddress = GL.getICD().glTexEnviv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 4);
        }

        JNI.callPV(target, pname, params, functionAddress);
    }

    public static void glTexEnvfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
        long functionAddress = GL.getICD().glTexEnvfv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 4);
        }

        JNI.callPV(target, pname, params, functionAddress);
    }

    public static void glTexGeniv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
        long functionAddress = GL.getICD().glTexGeniv;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 4);
        }

        JNI.callPV(coord, pname, params, functionAddress);
    }

    public static void glTexGenfv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
        long functionPointer = GL.getICD().glTexGenfv;
        if (Checks.CHECKS) {
            Checks.check(functionPointer);
            Checks.check(params, 4);
        }

        JNI.callPV(coord, pname, params, functionPointer);
    }

    public static void glTexGendv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLdouble const *") double[] params) {
        long functionPointer = GL.getICD().glTexGendv;
        if (Checks.CHECKS) {
            Checks.check(functionPointer);
            Checks.check(params, 4);
        }

        JNI.callPV(coord, pname, params, functionPointer);
    }

    public static void glTexImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") short[] pixels
    ) {
        GL11C.glTexImage1D(target, level, internalFormat, width, border, format, type, pixels);
    }

    public static void glTexImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") int[] pixels
    ) {
        GL11C.glTexImage1D(target, level, internalFormat, width, border, format, type, pixels);
    }

    public static void glTexImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") float[] pixels
    ) {
        GL11C.glTexImage1D(target, level, internalFormat, width, border, format, type, pixels);
    }

    public static void glTexImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") double[] pixels
    ) {
        GL11C.glTexImage1D(target, level, internalFormat, width, border, format, type, pixels);
    }

    public static void glTexImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") short[] pixels
    ) {
        GL11C.glTexImage2D(target, level, internalFormat, width, height, border, format, type, pixels);
    }

    public static void glTexImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") int[] pixels
    ) {
        GL11C.glTexImage2D(target, level, internalFormat, width, height, border, format, type, pixels);
    }

    public static void glTexImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") float[] pixels
    ) {
        GL11C.glTexImage2D(target, level, internalFormat, width, height, border, format, type, pixels);
    }

    public static void glTexImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int internalFormat,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLint") int border,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @Nullable @NativeType("void const *") double[] pixels
    ) {
        GL11C.glTexImage2D(target, level, internalFormat, width, height, border, format, type, pixels);
    }

    public static void glTexParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
        GL11C.glTexParameteriv(target, pname, params);
    }

    public static void glTexParameterfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
        GL11C.glTexParameterfv(target, pname, params);
    }

    public static void glTexSubImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xoffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") short[] pixels
    ) {
        GL11C.glTexSubImage1D(target, level, xoffset, width, format, type, pixels);
    }

    public static void glTexSubImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xoffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") int[] pixels
    ) {
        GL11C.glTexSubImage1D(target, level, xoffset, width, format, type, pixels);
    }

    public static void glTexSubImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xoffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") float[] pixels
    ) {
        GL11C.glTexSubImage1D(target, level, xoffset, width, format, type, pixels);
    }

    public static void glTexSubImage1D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xoffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") double[] pixels
    ) {
        GL11C.glTexSubImage1D(target, level, xoffset, width, format, type, pixels);
    }

    public static void glTexSubImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xoffset,
        @NativeType("GLint") int yoffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") short[] pixels
    ) {
        GL11C.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
    }

    public static void glTexSubImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xoffset,
        @NativeType("GLint") int yoffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") int[] pixels
    ) {
        GL11C.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
    }

    public static void glTexSubImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xoffset,
        @NativeType("GLint") int yoffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") float[] pixels
    ) {
        GL11C.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
    }

    public static void glTexSubImage2D(
        @NativeType("GLenum") int target,
        @NativeType("GLint") int level,
        @NativeType("GLint") int xoffset,
        @NativeType("GLint") int yoffset,
        @NativeType("GLsizei") int width,
        @NativeType("GLsizei") int height,
        @NativeType("GLenum") int format,
        @NativeType("GLenum") int type,
        @NativeType("void const *") double[] pixels
    ) {
        GL11C.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
    }

    public static void glVertex2fv(@NativeType("GLfloat const *") float[] coords) {
        long functionPointer = GL.getICD().glVertex2fv;
        if (Checks.CHECKS) {
            Checks.check(functionPointer);
            Checks.check(coords, 2);
        }

        JNI.callPV(coords, functionPointer);
    }

    public static void glVertex2sv(@NativeType("GLshort const *") short[] coords) {
        long functionPointer = GL.getICD().glVertex2sv;
        if (Checks.CHECKS) {
            Checks.check(functionPointer);
            Checks.check(coords, 2);
        }

        JNI.callPV(coords, functionPointer);
    }

    public static void glVertex2iv(@NativeType("GLint const *") int[] coords) {
        long functionPointer = GL.getICD().glVertex2iv;
        if (Checks.CHECKS) {
            Checks.check(functionPointer);
            Checks.check(coords, 2);
        }

        JNI.callPV(coords, functionPointer);
    }

    public static void glVertex2dv(@NativeType("GLdouble const *") double[] coords) {
        long functionPointer = GL.getICD().glVertex2dv;
        if (Checks.CHECKS) {
            Checks.check(functionPointer);
            Checks.check(coords, 2);
        }

        JNI.callPV(coords, functionPointer);
    }

    public static void glVertex3fv(@NativeType("GLfloat const *") float[] coords) {
        long functionPointer = GL.getICD().glVertex3fv;
        if (Checks.CHECKS) {
            Checks.check(functionPointer);
            Checks.check(coords, 3);
        }

        JNI.callPV(coords, functionPointer);
    }

    public static void glVertex3sv(@NativeType("GLshort const *") short[] coords) {
        long functionPointer = GL.getICD().glVertex3sv;
        if (Checks.CHECKS) {
            Checks.check(functionPointer);
            Checks.check(coords, 3);
        }

        JNI.callPV(coords, functionPointer);
    }

    public static void glVertex3iv(@NativeType("GLint const *") int[] coords) {
        long functionPointer = GL.getICD().glVertex3iv;
        if (Checks.CHECKS) {
            Checks.check(functionPointer);
            Checks.check(coords, 3);
        }

        JNI.callPV(coords, functionPointer);
    }

    public static void glVertex3dv(@NativeType("GLdouble const *") double[] coords) {
        long functionPointer = GL.getICD().glVertex3dv;
        if (Checks.CHECKS) {
            Checks.check(functionPointer);
            Checks.check(coords, 3);
        }

        JNI.callPV(coords, functionPointer);
    }

    public static void glVertex4fv(@NativeType("GLfloat const *") float[] coords) {
        long functionPointer = GL.getICD().glVertex4fv;
        if (Checks.CHECKS) {
            Checks.check(functionPointer);
            Checks.check(coords, 4);
        }

        JNI.callPV(coords, functionPointer);
    }

    public static void glVertex4sv(@NativeType("GLshort const *") short[] coords) {
        long functionPointer = GL.getICD().glVertex4sv;
        if (Checks.CHECKS) {
            Checks.check(functionPointer);
            Checks.check(coords, 4);
        }

        JNI.callPV(coords, functionPointer);
    }

    public static void glVertex4iv(@NativeType("GLint const *") int[] coords) {
        long functionPointer = GL.getICD().glVertex4iv;
        if (Checks.CHECKS) {
            Checks.check(functionPointer);
            Checks.check(coords, 4);
        }

        JNI.callPV(coords, functionPointer);
    }

    public static void glVertex4dv(@NativeType("GLdouble const *") double[] coords) {
        long functionPointer = GL.getICD().glVertex4dv;
        if (Checks.CHECKS) {
            Checks.check(functionPointer);
            Checks.check(coords, 4);
        }

        JNI.callPV(coords, functionPointer);
    }

    static {
        GL.initialize();
    }
}
